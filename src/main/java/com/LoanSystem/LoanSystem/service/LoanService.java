package com.LoanSystem.LoanSystem.service;

import com.LoanSystem.LoanSystem.dto.LoanRequest;
import com.LoanSystem.LoanSystem.dto.LoanResponse;
import com.LoanSystem.LoanSystem.entity.Customer;
import com.LoanSystem.LoanSystem.entity.Loan;
import com.LoanSystem.LoanSystem.entity.User;
import com.LoanSystem.LoanSystem.repository.CustomerRepository;
import com.LoanSystem.LoanSystem.repository.DocumentRepository;
import com.LoanSystem.LoanSystem.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class LoanService {
    
    @Autowired
    private LoanRepository loanRepository;
    
    @Autowired
    private CustomerRepository customerRepository;
    
    @Autowired
    private DocumentRepository documentRepository;
    
    @Autowired
    private AuthService authService;
    
    @Autowired
    private AuditLogService auditLogService;
    
    @Autowired
    private NotificationService notificationService;
    
    public LoanResponse createLoan(LoanRequest request) {
        User currentUser = authService.getCurrentUser();
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        
        if (request.getLoanType() == null || request.getLoanType().isBlank()) {
            throw new RuntimeException("Loan type is required");
        }
        
        // Generate unique loan number
        String loanNumber = generateLoanNumber();
        
        Loan loan = new Loan();
        loan.setLoanNumber(loanNumber);
        loan.setCustomer(customer);
        loan.setLoanType(request.getLoanType());
        loan.setAmount(request.getAmount());
        loan.setInterestRate(request.getInterestRate());
        loan.setDurationMonths(request.getDurationMonths());
        loan.setPurpose(request.getPurpose());
        loan.setCollateralDescription(request.getCollateralDescription());
        loan.setCreatedBy(currentUser);
        
        Loan savedLoan = loanRepository.save(loan);
        
        // Log the action
        auditLogService.logUserAction(currentUser, "CREATE_LOAN", "LOAN", savedLoan.getId(), 
                null, "Loan created: " + loanNumber + " for amount: " + request.getAmount(), null, null);
        
        // Create notification for customer
        notificationService.createNotification(
                "LOAN_CREATED",
                "Loan Application Submitted",
                "Your loan application " + loanNumber + " has been submitted and is under review.",
                savedLoan,
                customer,
                null
        );
        
        return new LoanResponse(savedLoan);
    }
    
    public List<LoanResponse> getAllLoans() {
        User currentUser = authService.getCurrentUser();
        List<Loan> loans;
        
        // Role-based access control
        if (currentUser.getRole() == User.UserRole.SYSTEM_ADMIN || 
            currentUser.getRole() == User.UserRole.COMPLIANCE_OFFICER) {
            loans = loanRepository.findAll();
        } else {
            // Branch-based access: CSA, Loan Processing Officer, Credit Manager can only see loans from their branch
            loans = loanRepository.findByBranch(currentUser.getBranch());
        }
        
        return loans.stream().map(loan -> {
            Long docCount = documentRepository.countByLoanId(loan.getId());
            return new LoanResponse(loan, docCount);
        }).collect(Collectors.toList());
    }
    
    public List<LoanResponse> getLoansByStatus(Loan.LoanStatus status) {
        User currentUser = authService.getCurrentUser();
        List<Loan> loans;
        
        if (currentUser.getRole() == User.UserRole.SYSTEM_ADMIN || 
            currentUser.getRole() == User.UserRole.COMPLIANCE_OFFICER) {
            loans = loanRepository.findByStatus(status);
        } else {
            // Branch-based access: CSA, Loan Processing Officer, Credit Manager can only see loans from their branch
            loans = loanRepository.findByStatusAndBranch(status, currentUser.getBranch());
        }
        
        return loans.stream().map(loan -> {
            Long docCount = documentRepository.countByLoanId(loan.getId());
            return new LoanResponse(loan, docCount);
        }).collect(Collectors.toList());
    }
    
    public Optional<LoanResponse> getLoanById(Long id) {
        return loanRepository.findById(id).map(loan -> {
            Long docCount = documentRepository.countByLoanId(loan.getId());
            return new LoanResponse(loan, docCount);
        });
    }
    
    public Optional<LoanResponse> getLoanByLoanNumber(String loanNumber) {
        return loanRepository.findByLoanNumber(loanNumber).map(LoanResponse::new);
    }
    
    public List<LoanResponse> getLoansByCustomer(Long customerId) {
        List<Loan> loans = loanRepository.findByCustomer_Id(customerId);
        return loans.stream().map(LoanResponse::new).collect(Collectors.toList());
    }
    
    public LoanResponse verifyLoan(Long loanId, String reviewNotes) {
        User currentUser = authService.getCurrentUser();
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
        
        if (loan.getStatus() != Loan.LoanStatus.PENDING) {
            throw new RuntimeException("Loan is not in pending status");
        }
        
        loan.setStatus(Loan.LoanStatus.VERIFIED);
        loan.setReviewedBy(currentUser);
        loan.setReviewNotes(reviewNotes);
        
        Loan savedLoan = loanRepository.save(loan);
        
        // Log the action
        auditLogService.logUserAction(currentUser, "VERIFY_LOAN", "LOAN", savedLoan.getId(), 
                "Status: PENDING", "Status: VERIFIED, Notes: " + reviewNotes, null, null);
        
        // Create notification for customer
        notificationService.createNotification(
                "LOAN_VERIFIED",
                "Loan Application Verified",
                "Your loan application " + loan.getLoanNumber() + " has been verified and forwarded for approval.",
                savedLoan,
                loan.getCustomer(),
                null
        );
        
        return new LoanResponse(savedLoan);
    }
    
    public LoanResponse approveLoan(Long loanId, String approvalNotes) {
        User currentUser = authService.getCurrentUser();
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
        
        if (loan.getStatus() != Loan.LoanStatus.VERIFIED) {
            throw new RuntimeException("Loan must be verified before approval");
        }
        
        loan.setStatus(Loan.LoanStatus.APPROVED);
        loan.setApprovedBy(currentUser);
        loan.setApprovalNotes(approvalNotes);
        
        Loan savedLoan = loanRepository.save(loan);
        
        // Log the action
        auditLogService.logUserAction(currentUser, "APPROVE_LOAN", "LOAN", savedLoan.getId(), 
                "Status: VERIFIED", "Status: APPROVED, Notes: " + approvalNotes, null, null);
        
        // Create notification for customer
        notificationService.createNotification(
                "LOAN_APPROVED",
                "Loan Application Approved",
                "Congratulations! Your loan application " + loan.getLoanNumber() + " has been approved.",
                savedLoan,
                loan.getCustomer(),
                null
        );
        
        return new LoanResponse(savedLoan);
    }
    
    public LoanResponse rejectLoan(Long loanId, String rejectionReason) {
        User currentUser = authService.getCurrentUser();
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
        
        if (loan.getStatus() != Loan.LoanStatus.VERIFIED && loan.getStatus() != Loan.LoanStatus.PENDING) {
            throw new RuntimeException("Loan cannot be rejected in current status");
        }
        
        loan.setStatus(Loan.LoanStatus.REJECTED);
        loan.setApprovedBy(currentUser);
        loan.setRejectionReason(rejectionReason);
        
        Loan savedLoan = loanRepository.save(loan);
        
        // Log the action
        auditLogService.logUserAction(currentUser, "REJECT_LOAN", "LOAN", savedLoan.getId(), 
                "Status: " + loan.getStatus(), "Status: REJECTED, Reason: " + rejectionReason, null, null);
        
        // Create notification for customer
        notificationService.createNotification(
                "LOAN_REJECTED",
                "Loan Application Rejected",
                "Your loan application " + loan.getLoanNumber() + " has been rejected. Reason: " + rejectionReason,
                savedLoan,
                loan.getCustomer(),
                null
        );
        
        return new LoanResponse(savedLoan);
    }
    
    public LoanResponse disburseLoan(Long loanId) {
        User currentUser = authService.getCurrentUser();
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
        
        if (loan.getStatus() != Loan.LoanStatus.APPROVED) {
            throw new RuntimeException("Loan must be approved before disbursement");
        }
        
        loan.setStatus(Loan.LoanStatus.DISBURSED);
        loan.setDisbursedBy(currentUser);
        loan.setDisbursementDate(LocalDate.now());
        loan.setDueDate(LocalDate.now().plusMonths(loan.getDurationMonths()));
        
        Loan savedLoan = loanRepository.save(loan);
        
        // Log the action
        auditLogService.logUserAction(currentUser, "DISBURSE_LOAN", "LOAN", savedLoan.getId(), 
                "Status: APPROVED", "Status: DISBURSED, Date: " + loan.getDisbursementDate(), null, null);
        
        // Create notification for customer
        notificationService.createNotification(
                "LOAN_DISBURSED",
                "Loan Disbursed",
                "Your loan " + loan.getLoanNumber() + " has been disbursed to your account.",
                savedLoan,
                loan.getCustomer(),
                null
        );
        
        return new LoanResponse(savedLoan);
    }
    
    private String generateLoanNumber() {
        // Generate loan number in format LOAN001, LOAN002, etc.
        Long count = loanRepository.count();
        return String.format("LOAN%03d", count + 1);
    }
}
