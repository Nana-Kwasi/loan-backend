package com.LoanSystem.LoanSystem.controller;

import com.LoanSystem.LoanSystem.entity.Loan;
import com.LoanSystem.LoanSystem.entity.Customer;
import com.LoanSystem.LoanSystem.entity.User;
import com.LoanSystem.LoanSystem.dto.LoanRequest;
import java.math.BigDecimal;
import com.LoanSystem.LoanSystem.repository.LoanRepository;
import com.LoanSystem.LoanSystem.repository.CustomerRepository;
import com.LoanSystem.LoanSystem.repository.UserRepository;
import com.LoanSystem.LoanSystem.repository.DocumentRepository;
import com.LoanSystem.LoanSystem.service.AuditLogService;
import com.LoanSystem.LoanSystem.dto.LoanResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class LoanController {

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DocumentRepository documentRepository;

    @Autowired
    private AuditLogService auditLogService;

    // Get all loans - restricted by role
    @GetMapping("/loans")
    public ResponseEntity<?> getAllLoans(Authentication authentication) {
        System.out.println("=== GET ALL LOANS ENDPOINT CALLED ===");
        User currentUser = userRepository.findByUsername(authentication.getName())
                                        .orElseThrow(() -> new RuntimeException("User not found"));
        
        System.out.println("LoanController - User: " + currentUser.getUsername() + ", Role: " + currentUser.getRole());
        
        List<Loan> loans;
        
        switch (currentUser.getRole()) {
            case CSA:
                // CSA can see loans they created AND loans created by other CSAs in their branch
                // This allows CSAs to collaborate within their branch
                System.out.println("CSA role - fetching loans for branch: " + currentUser.getBranch());
                loans = loanRepository.findByBranch(currentUser.getBranch());
                System.out.println("Found " + loans.size() + " loans for CSA branch");
                break;
            case LOAN_PROCESSING_OFFICER:
                // Loan Processing Officer can only see loans from their branch
                System.out.println("LPO role - fetching loans for branch: " + currentUser.getBranch());
                loans = loanRepository.findByBranch(currentUser.getBranch());
                System.out.println("Found " + loans.size() + " loans for LPO branch");
                break;
            case CREDIT_MANAGER:
                // Credit Manager can only see loans from their branch
                System.out.println("Credit Manager role - fetching loans for branch: " + currentUser.getBranch());
                loans = loanRepository.findByBranch(currentUser.getBranch());
                System.out.println("Found " + loans.size() + " loans for Credit Manager branch");
                break;
            case SYSTEM_ADMIN:
            case COMPLIANCE_OFFICER:
                // These roles can see all loans
                System.out.println("Advanced role - fetching all loans");
                loans = loanRepository.findAll();
                break;
            default:
                System.out.println("Access denied for role: " + currentUser.getRole());
                return ResponseEntity.status(403).body("Access denied");
        }
        
        System.out.println("Found " + loans.size() + " loans");
        for (Loan loan : loans) {
            System.out.println("Loan ID: " + loan.getId() + ", Status: " + loan.getStatus() + ", Customer: " + loan.getCustomer().getFirstName());
        }
        
        // Convert to LoanResponse with document counts
        List<LoanResponse> loanResponses = loans.stream().map(loan -> {
            Long docCount = documentRepository.countByLoanId(loan.getId());
            return new LoanResponse(loan, docCount);
        }).collect(Collectors.toList());
        
        System.out.println("=== GET ALL LOANS SUCCESS ===");
        return ResponseEntity.ok(loanResponses);
    }

    // Create loan - Only CSA can create new loan applications
    @PostMapping("/loans")
    public ResponseEntity<?> createLoan(@Valid @RequestBody LoanRequest loanRequest, 
                                          Authentication authentication) {
        try {
            // Get current user
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));
            
            // Only CSA can create new loan applications
            if (currentUser.getRole() != User.UserRole.CSA) {
                return ResponseEntity.status(403).body("Only CSA can create new loan applications");
            }

            // Get customer
            Customer customer = customerRepository.findById(loanRequest.getCustomerId())
                                                .orElseThrow(() -> new RuntimeException("Customer not found"));
            
            System.out.println("=== CREATE LOAN DEBUG ===");
            System.out.println("Employment Type: " + loanRequest.getEmploymentType());
            System.out.println("Information Correct: " + loanRequest.getInformationCorrect());
            System.out.println("Authorization Debit: " + loanRequest.getAuthorizationDebit());

            // Generate unique loan number
            String loanNumber = "LN" + System.currentTimeMillis();

            Loan loan = new Loan();
            loan.setLoanNumber(loanNumber);
            loan.setCustomer(customer);
            
            // Fix amount mapping: amount_requested = principal, amount = total (principal + interest)
            BigDecimal principalAmount = loanRequest.getAmount();
            loan.setAmountRequested(principalAmount); // Store the principal amount requested
            
            // Calculate total amount with interest (5% annual rate)
            BigDecimal interestRate = new BigDecimal("5.0"); // 5% annual rate
            BigDecimal durationYears = new BigDecimal(loanRequest.getDurationMonths()).divide(new BigDecimal("12"), 4, java.math.RoundingMode.HALF_UP);
            BigDecimal interest = principalAmount.multiply(interestRate.divide(new BigDecimal("100"))).multiply(durationYears);
            BigDecimal totalAmount = principalAmount.add(interest);
            
            loan.setAmount(totalAmount); // Store total amount (principal + interest)
            loan.setInterestRate(interestRate);
            loan.setDurationMonths(loanRequest.getDurationMonths());
            
            // Set due date (1 year from application date)
            loan.setDueDate(LocalDate.now().plusYears(1));
            
            // Set loan type and purpose correctly
            loan.setLoanType(loanRequest.getLoanType());
            loan.setPurpose(loanRequest.getPurpose());
            loan.setPurposeOfLoan(loanRequest.getPurposeOfLoan());
            loan.setCollateralDescription(loanRequest.getCollateralDescription());
            
            // Guarantor information (should not be auto-filled)
            loan.setGuarantorName(loanRequest.getGuarantorName());
            loan.setGuarantorContact(loanRequest.getGuarantorContact());
            
            // Personal Information
            loan.setFirstName(loanRequest.getFirstName());
            loan.setSurname(loanRequest.getSurname());
            loan.setMiddleName(loanRequest.getMiddleName());
            loan.setMaidenName(loanRequest.getMaidenName());
            if (loanRequest.getDateOfBirth() != null && !loanRequest.getDateOfBirth().isEmpty()) {
                loan.setDateOfBirth(LocalDate.parse(loanRequest.getDateOfBirth()));
            }
            loan.setGender(loanRequest.getGender());
            loan.setNationality(loanRequest.getNationality());
            loan.setPlaceOfBirth(loanRequest.getPlaceOfBirth());
            loan.setMaritalStatus(loanRequest.getMaritalStatus());
            loan.setNumberOfDependents(loanRequest.getNumberOfDependents());
            loan.setResidentialAddress(loanRequest.getResidentialAddress());
            loan.setPostalAddress(loanRequest.getPostalAddress());
            loan.setLandmark(loanRequest.getLandmark());
            loan.setResidentialStatus(loanRequest.getResidentialStatus());
            loan.setYearsAtCurrentAddress(loanRequest.getYearsAtCurrentAddress());
            
            // Identification
            loan.setIdType(loanRequest.getIdType());
            loan.setIdNumber(loanRequest.getIdNumber());
            if (loanRequest.getIdIssueDate() != null && !loanRequest.getIdIssueDate().isEmpty()) {
                loan.setIdIssueDate(LocalDate.parse(loanRequest.getIdIssueDate()));
            }
            if (loanRequest.getIdExpiryDate() != null && !loanRequest.getIdExpiryDate().isEmpty()) {
                loan.setIdExpiryDate(LocalDate.parse(loanRequest.getIdExpiryDate()));
            }
            loan.setSsfNumber(loanRequest.getSsfNumber());
            
            // Contact Information
            loan.setMobileNumber(loanRequest.getMobileNumber());
            loan.setEmailAddress(loanRequest.getEmailAddress());
            loan.setTelephoneHome(loanRequest.getTelephoneHome());
            loan.setTelephoneOffice(loanRequest.getTelephoneOffice());
            
            // Employment Details
            loan.setEmploymentType(loanRequest.getEmploymentType());
            loan.setEmployerName(loanRequest.getEmployerName());
            loan.setEmployerAddress(loanRequest.getEmployerAddress());
            loan.setOccupation(loanRequest.getOccupation());
            loan.setPositionHeld(loanRequest.getPositionHeld());
            loan.setYearsInCurrentJob(loanRequest.getYearsInCurrentJob());
            loan.setPreviousEmployment(loanRequest.getPreviousEmployment());
            
            // Loan Request Details
            loan.setLoanDurationMonths(loanRequest.getDurationMonths()); // Use the same duration as durationMonths
            loan.setPurposeOfLoan(loanRequest.getPurposeOfLoan());
            loan.setCustomerAccountNumber(loanRequest.getCustomerAccountNumber());
            
            // Next of Kin / Emergency Contact
            loan.setContactPersonName(loanRequest.getContactPersonName());
            loan.setRelationshipToApplicant(loanRequest.getRelationshipToApplicant());
            loan.setContactPersonPhone(loanRequest.getContactPersonPhone());
            
            // Financial / Income Details
            loan.setGrossAnnualIncome(loanRequest.getGrossAnnualIncome());
            loan.setNetMonthlyIncome(loanRequest.getNetMonthlyIncome());
            loan.setMonthlyExpenses(loanRequest.getMonthlyExpenses());
            loan.setExistingLoans(loanRequest.getExistingLoans());
            loan.setDisposableIncome(loanRequest.getDisposableIncome());
            
            // Declaration & Consent
            if (loanRequest.getSignatureDate() != null && !loanRequest.getSignatureDate().isEmpty()) {
                loan.setSignatureDate(LocalDate.parse(loanRequest.getSignatureDate()));
            } else {
                loan.setSignatureDate(LocalDate.now()); // Set current date if not provided
            }
            // Ensure boolean values are properly set (not null)
            loan.setInformationCorrect(loanRequest.getInformationCorrect() != null ? loanRequest.getInformationCorrect() : false);
            loan.setAuthorizationDebit(loanRequest.getAuthorizationDebit() != null ? loanRequest.getAuthorizationDebit() : false);
            
            loan.setApplicationDate(LocalDateTime.now());
            loan.setStatus(Loan.LoanStatus.PENDING);
            loan.setCreatedBy(currentUser);
            loan.setCreatedAt(LocalDateTime.now());

            Loan savedLoan = loanRepository.save(loan);

            // Log the action
            auditLogService.logUserAction(currentUser, "CREATE_LOAN", "Loan", savedLoan.getId());

            return ResponseEntity.ok(savedLoan);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Loan Processing Officer (LPO) endpoints
    @PostMapping("/lpo/loans/{id}/verify")
    public ResponseEntity<?> verifyLoan(@PathVariable Long id, 
                                          @RequestBody VerificationRequest request,
                                          Authentication authentication) {
        System.out.println("=== VERIFY LOAN ENDPOINT CALLED ===");
        System.out.println("Loan ID: " + id);
        System.out.println("Request body: " + request);
        System.out.println("Authentication: " + authentication.getName());
        
        try {
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));
            
            System.out.println("Current user: " + currentUser.getUsername() + ", Role: " + currentUser.getRole());
            
            // Only LPO can verify loans
            if (currentUser.getRole() != User.UserRole.LOAN_PROCESSING_OFFICER) {
                System.out.println("Access denied - not LPO");
                return ResponseEntity.status(403).body("Only Loan Processing Officer can verify loans");
            }

            Optional<Loan> loanOpt = loanRepository.findById(id);
            if (loanOpt.isEmpty()) {
                System.out.println("Loan not found with ID: " + id);
                return ResponseEntity.notFound().build();
            }

            Loan loan = loanOpt.get();
            System.out.println("Found loan: " + loan.getId() + ", Status: " + loan.getStatus());
            
            // Only verify pending loans
            if (loan.getStatus() != Loan.LoanStatus.PENDING) {
                System.out.println("Cannot verify - loan status is: " + loan.getStatus());
                return ResponseEntity.badRequest().body("Only pending loans can be verified");
            }

            System.out.println("Updating loan status from PENDING to VERIFIED");
            loan.setStatus(Loan.LoanStatus.VERIFIED);
            loan.setReviewNotes(request.getReviewNotes());
            loan.setReviewedBy(currentUser);
            loan.setUpdatedAt(LocalDateTime.now());

            System.out.println("Saving loan to database...");
            Loan updatedLoan = loanRepository.save(loan);
            System.out.println("Loan saved successfully. New status: " + updatedLoan.getStatus());

            // Log the action
            auditLogService.logUserAction(currentUser, "VERIFY_LOAN", "Loan", updatedLoan.getId());
            System.out.println("Audit log created");

            System.out.println("=== VERIFY LOAN SUCCESS ===");
            return ResponseEntity.ok(updatedLoan);
        } catch (Exception e) {
            System.err.println("=== VERIFY LOAN ERROR ===");
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Error verifying loan: " + e.getMessage());
        }
    }

    // LPO can add internal remarks to pending loans
    @PostMapping("/lpo/loans/{id}/remarks")
    public ResponseEntity<?> addRemarks(@PathVariable Long id, 
                                       @RequestBody VerificationRequest request,
                                       Authentication authentication) {
        try {
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));
            
            // Only LPO can add remarks
            if (currentUser.getRole() != User.UserRole.LOAN_PROCESSING_OFFICER) {
                return ResponseEntity.status(403).body("Only Loan Processing Officer can add remarks");
            }

            Optional<Loan> loanOpt = loanRepository.findById(id);
            if (loanOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            Loan loan = loanOpt.get();
            
            // Add remarks to pending loans
            if (loan.getStatus() != Loan.LoanStatus.PENDING) {
                return ResponseEntity.badRequest().body("Remarks can only be added to pending loans");
            }

            loan.setReviewNotes(request.getReviewNotes());
            loan.setUpdatedAt(LocalDateTime.now());

            Loan updatedLoan = loanRepository.save(loan);

            // Log the action
            auditLogService.logUserAction(currentUser, "ADD_REMARKS", "Loan", updatedLoan.getId());

            return ResponseEntity.ok(updatedLoan);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error adding remarks: " + e.getMessage());
        }
    }

    // Credit Manager endpoints
    @PostMapping("/credit-manager/loans/{id}/approve")
    public ResponseEntity<?> approveLoan(@PathVariable Long id, 
                                           @RequestBody ApprovalRequest request,
                                           Authentication authentication) {
        try {
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));
            
            // Only Credit Manager can approve loans
            if (currentUser.getRole() != User.UserRole.CREDIT_MANAGER) {
                return ResponseEntity.status(403).body("Only Credit Manager can approve loans");
            }

            Optional<Loan> loanOpt = loanRepository.findById(id);
            if (loanOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            Loan loan = loanOpt.get();
            
            // Only verified loans can be approved
            if (loan.getStatus() != Loan.LoanStatus.VERIFIED) {
                return ResponseEntity.badRequest().body("Only verified loans can be approved");
            }

            loan.setStatus(Loan.LoanStatus.APPROVED);
            loan.setApprovalNotes(request.getApprovalNotes());
            loan.setApprovedBy(currentUser);
            loan.setUpdatedAt(LocalDateTime.now());

            Loan updatedLoan = loanRepository.save(loan);

            // Log the action
            auditLogService.logUserAction(currentUser, "APPROVE_LOAN", "Loan", updatedLoan.getId());

            return ResponseEntity.ok(updatedLoan);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error approving loan: " + e.getMessage());
        }
    }

    @PostMapping("/credit-manager/loans/{id}/reject")
    public ResponseEntity<?> rejectLoan(@PathVariable Long id, 
                                          @RequestBody RejectionRequest request,
                                          Authentication authentication) {
        try {
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));
            
            // Only Credit Manager can reject loans
            if (currentUser.getRole() != User.UserRole.CREDIT_MANAGER) {
                return ResponseEntity.status(403).body("Only Credit Manager can reject loans");
            }

            Optional<Loan> loanOpt = loanRepository.findById(id);
            if (loanOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            Loan loan = loanOpt.get();
            
            // Only verified loans can be rejected
            if (loan.getStatus() != Loan.LoanStatus.VERIFIED) {
                return ResponseEntity.badRequest().body("Only verified loans can be rejected");
            }

            loan.setStatus(Loan.LoanStatus.REJECTED);
            loan.setRejectionReason(request.getRejectionReason());
            loan.setApprovedBy(currentUser);
            loan.setUpdatedAt(LocalDateTime.now());

            Loan updatedLoan = loanRepository.save(loan);

            // Log the action
            auditLogService.logUserAction(currentUser, "REJECT_LOAN", "Loan", updatedLoan.getId());

            return ResponseEntity.ok(updatedLoan);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error rejecting loan: " + e.getMessage());
        }
    }

    // Disbursement endpoint - Only Credit Manager can disburse
    @PostMapping("/credit-manager/loans/{id}/disburse")
    public ResponseEntity<?> disburseLoan(@PathVariable Long id, 
                                            Authentication authentication) {
        try {
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));
            
            // Only Credit Manager can disburse loans
            if (currentUser.getRole() != User.UserRole.CREDIT_MANAGER) {
                return ResponseEntity.status(403).body("Only Credit Manager can disburse loans");
            }

            Optional<Loan> loanOpt = loanRepository.findById(id);
            if (loanOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            Loan loan = loanOpt.get();
            
            // Only approved loans can be disbursed
            if (loan.getStatus() != Loan.LoanStatus.APPROVED) {
                return ResponseEntity.badRequest().body("Only approved loans can be disbursed");
            }

            loan.setStatus(Loan.LoanStatus.DISBURSED);
            loan.setDisbursementDate(LocalDateTime.now().toLocalDate());
            loan.setDisbursedBy(currentUser);
            loan.setUpdatedAt(LocalDateTime.now());

            Loan updatedLoan = loanRepository.save(loan);

            // Log the action
            auditLogService.logUserAction(currentUser, "DISBURSE_LOAN", "Loan", updatedLoan.getId());

            return ResponseEntity.ok(updatedLoan);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error disbursing loan: " + e.getMessage());
        }
    }

    // Request DTOs

    public static class VerificationRequest {
        private String reviewNotes;
        public String getReviewNotes() { return reviewNotes; }
        public void setReviewNotes(String reviewNotes) { this.reviewNotes = reviewNotes; }
    }

    public static class ApprovalRequest {
        private String approvalNotes;
        public String getApprovalNotes() { return approvalNotes; }
        public void setApprovalNotes(String approvalNotes) { this.approvalNotes = approvalNotes; }
    }

    public static class RejectionRequest {
        private String rejectionReason;
        public String getRejectionReason() { return rejectionReason; }
        public void setRejectionReason(String rejectionReason) { this.rejectionReason = rejectionReason; }
    }
}