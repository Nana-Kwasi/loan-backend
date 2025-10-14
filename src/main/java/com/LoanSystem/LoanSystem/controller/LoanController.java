package com.LoanSystem.LoanSystem.controller;

import com.LoanSystem.LoanSystem.entity.Loan;
import com.LoanSystem.LoanSystem.entity.Customer;
import com.LoanSystem.LoanSystem.entity.User;
import java.math.BigDecimal;
import com.LoanSystem.LoanSystem.repository.LoanRepository;
import com.LoanSystem.LoanSystem.repository.CustomerRepository;
import com.LoanSystem.LoanSystem.repository.UserRepository;
import com.LoanSystem.LoanSystem.service.AuditLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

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
    private AuditLogService auditLogService;

    // CSA endpoints
    @GetMapping("/csa/loans")
    public ResponseEntity<List<Loan>> getAllLoans() {
        List<Loan> loans = loanRepository.findAll();
        return ResponseEntity.ok(loans);
    }

    @PostMapping("/csa/loans")
    public ResponseEntity<Loan> createLoan(@Valid @RequestBody LoanRequest loanRequest, 
                                          Authentication authentication) {
        try {
            // Get current user
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));

            // Get customer
            Customer customer = customerRepository.findById(loanRequest.getCustomerId())
                                                .orElseThrow(() -> new RuntimeException("Customer not found"));

            // Generate unique loan number
            String loanNumber = "LN" + System.currentTimeMillis();

            Loan loan = new Loan();
            loan.setLoanNumber(loanNumber);
            loan.setCustomer(customer);
            loan.setAmount(BigDecimal.valueOf(loanRequest.getAmount()));
            loan.setInterestRate(BigDecimal.valueOf(loanRequest.getInterestRate()));
            loan.setDurationMonths(loanRequest.getDurationMonths());
            loan.setPurpose(loanRequest.getPurpose());
            loan.setCollateralDescription(loanRequest.getCollateralDescription());
            loan.setLoanType(loanRequest.getLoanType());
            loan.setGuarantorName(loanRequest.getGuarantorName());
            loan.setGuarantorContact(loanRequest.getGuarantorContact());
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

    // Loan Officer endpoints
    @PostMapping("/loan-officer/loans/{id}/verify")
    public ResponseEntity<Loan> verifyLoan(@PathVariable Long id, 
                                          @RequestBody VerificationRequest request,
                                          Authentication authentication) {
        try {
            Optional<Loan> loanOpt = loanRepository.findById(id);
            if (loanOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            Loan loan = loanOpt.get();
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));

            loan.setStatus(Loan.LoanStatus.VERIFIED);
            loan.setReviewNotes(request.getReviewNotes());
            loan.setReviewedBy(currentUser);
            loan.setUpdatedAt(LocalDateTime.now());

            Loan updatedLoan = loanRepository.save(loan);

            // Log the action
            auditLogService.logUserAction(currentUser, "VERIFY_LOAN", "Loan", updatedLoan.getId());

            return ResponseEntity.ok(updatedLoan);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Credit Manager endpoints
    @PostMapping("/credit-manager/loans/{id}/approve")
    public ResponseEntity<Loan> approveLoan(@PathVariable Long id, 
                                           @RequestBody ApprovalRequest request,
                                           Authentication authentication) {
        try {
            Optional<Loan> loanOpt = loanRepository.findById(id);
            if (loanOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            Loan loan = loanOpt.get();
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));

            loan.setStatus(Loan.LoanStatus.APPROVED);
            loan.setApprovalNotes(request.getApprovalNotes());
            loan.setApprovedBy(currentUser);
            loan.setUpdatedAt(LocalDateTime.now());

            Loan updatedLoan = loanRepository.save(loan);

            // Log the action
            auditLogService.logUserAction(currentUser, "APPROVE_LOAN", "Loan", updatedLoan.getId());

            return ResponseEntity.ok(updatedLoan);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/credit-manager/loans/{id}/reject")
    public ResponseEntity<Loan> rejectLoan(@PathVariable Long id, 
                                          @RequestBody RejectionRequest request,
                                          Authentication authentication) {
        try {
            Optional<Loan> loanOpt = loanRepository.findById(id);
            if (loanOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            Loan loan = loanOpt.get();
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));

            loan.setStatus(Loan.LoanStatus.REJECTED);
            loan.setRejectionReason(request.getRejectionReason());
            loan.setApprovedBy(currentUser);
            loan.setUpdatedAt(LocalDateTime.now());

            Loan updatedLoan = loanRepository.save(loan);

            // Log the action
            auditLogService.logUserAction(currentUser, "REJECT_LOAN", "Loan", updatedLoan.getId());

            return ResponseEntity.ok(updatedLoan);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Admin endpoints
    @PostMapping("/admin/loans/{id}/disburse")
    public ResponseEntity<Loan> disburseLoan(@PathVariable Long id, 
                                            Authentication authentication) {
        try {
            Optional<Loan> loanOpt = loanRepository.findById(id);
            if (loanOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            Loan loan = loanOpt.get();
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));

            loan.setStatus(Loan.LoanStatus.DISBURSED);
            loan.setDisbursementDate(LocalDateTime.now().toLocalDate());
            loan.setDisbursedBy(currentUser);
            loan.setUpdatedAt(LocalDateTime.now());

            Loan updatedLoan = loanRepository.save(loan);

            // Log the action
            auditLogService.logUserAction(currentUser, "DISBURSE_LOAN", "Loan", updatedLoan.getId());

            return ResponseEntity.ok(updatedLoan);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Request DTOs
    public static class LoanRequest {
        private Long customerId;
        private Double amount;
        private Double interestRate;
        private Integer durationMonths;
        private String purpose;
        private String collateralDescription;
        private String loanType;
        private String guarantorName;
        private String guarantorContact;

        // Getters and setters
        public Long getCustomerId() { return customerId; }
        public void setCustomerId(Long customerId) { this.customerId = customerId; }
        public Double getAmount() { return amount; }
        public void setAmount(Double amount) { this.amount = amount; }
        public Double getInterestRate() { return interestRate; }
        public void setInterestRate(Double interestRate) { this.interestRate = interestRate; }
        public Integer getDurationMonths() { return durationMonths; }
        public void setDurationMonths(Integer durationMonths) { this.durationMonths = durationMonths; }
        public String getPurpose() { return purpose; }
        public void setPurpose(String purpose) { this.purpose = purpose; }
        public String getCollateralDescription() { return collateralDescription; }
        public void setCollateralDescription(String collateralDescription) { this.collateralDescription = collateralDescription; }
        public String getLoanType() { return loanType; }
        public void setLoanType(String loanType) { this.loanType = loanType; }
        public String getGuarantorName() { return guarantorName; }
        public void setGuarantorName(String guarantorName) { this.guarantorName = guarantorName; }
        public String getGuarantorContact() { return guarantorContact; }
        public void setGuarantorContact(String guarantorContact) { this.guarantorContact = guarantorContact; }
    }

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