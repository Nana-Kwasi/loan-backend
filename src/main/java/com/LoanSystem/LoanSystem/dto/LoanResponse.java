// package com.LoanSystem.LoanSystem.dto;

// import com.LoanSystem.LoanSystem.entity.Loan;

// import java.math.BigDecimal;
// import java.time.LocalDate;
// import java.time.LocalDateTime;

// public class LoanResponse {
    
//     private Long id;
//     private String loanNumber;
//     private CustomerSummary customer;
//     private BigDecimal amount;
//     private BigDecimal interestRate;
//     private Integer durationMonths;
//     private String purpose;
//     private String collateralDescription;
//     private String status;
//     private UserSummary createdBy;
//     private UserSummary reviewedBy;
//     private UserSummary approvedBy;
//     private UserSummary disbursedBy;
//     private String reviewNotes;
//     private String approvalNotes;
//     private String rejectionReason;
//     private LocalDate disbursementDate;
//     private LocalDate dueDate;
//     private LocalDateTime createdAt;
//     private LocalDateTime updatedAt;
    
//     // Calculated fields
//     private BigDecimal totalInterest;
//     private BigDecimal totalAmount;
//     private BigDecimal monthlyPayment;
    
//     public LoanResponse() {}
    
//     public LoanResponse(Loan loan) {
//         this.id = loan.getId();
//         this.loanNumber = loan.getLoanNumber();
//         this.customer = new CustomerSummary(loan.getCustomer());
//         this.amount = loan.getAmount();
//         this.interestRate = loan.getInterestRate();
//         this.durationMonths = loan.getDurationMonths();
//         this.purpose = loan.getPurpose();
//         this.collateralDescription = loan.getCollateralDescription();
//         this.status = loan.getStatus().name();
//         this.createdBy = loan.getCreatedBy() != null ? new UserSummary(loan.getCreatedBy()) : null;
//         this.reviewedBy = loan.getReviewedBy() != null ? new UserSummary(loan.getReviewedBy()) : null;
//         this.approvedBy = loan.getApprovedBy() != null ? new UserSummary(loan.getApprovedBy()) : null;
//         this.disbursedBy = loan.getDisbursedBy() != null ? new UserSummary(loan.getDisbursedBy()) : null;
//         this.reviewNotes = loan.getReviewNotes();
//         this.approvalNotes = loan.getApprovalNotes();
//         this.rejectionReason = loan.getRejectionReason();
//         this.disbursementDate = loan.getDisbursementDate();
//         this.dueDate = loan.getDueDate();
//         this.createdAt = loan.getCreatedAt();
//         this.updatedAt = loan.getUpdatedAt();
//         this.totalInterest = loan.getTotalInterest();
//         this.totalAmount = loan.getTotalAmount();
//         this.monthlyPayment = loan.getMonthlyPayment();
//     }
    
//     // Getters and Setters
//     public Long getId() {
//         return id;
//     }
    
//     public void setId(Long id) {
//         this.id = id;
//     }
    
//     public String getLoanNumber() {
//         return loanNumber;
//     }
    
//     public void setLoanNumber(String loanNumber) {
//         this.loanNumber = loanNumber;
//     }
    
//     public CustomerSummary getCustomer() {
//         return customer;
//     }
    
//     public void setCustomer(CustomerSummary customer) {
//         this.customer = customer;
//     }
    
//     public BigDecimal getAmount() {
//         return amount;
//     }
    
//     public void setAmount(BigDecimal amount) {
//         this.amount = amount;
//     }
    
//     public BigDecimal getInterestRate() {
//         return interestRate;
//     }
    
//     public void setInterestRate(BigDecimal interestRate) {
//         this.interestRate = interestRate;
//     }
    
//     public Integer getDurationMonths() {
//         return durationMonths;
//     }
    
//     public void setDurationMonths(Integer durationMonths) {
//         this.durationMonths = durationMonths;
//     }
    
//     public String getPurpose() {
//         return purpose;
//     }
    
//     public void setPurpose(String purpose) {
//         this.purpose = purpose;
//     }
    
//     public String getCollateralDescription() {
//         return collateralDescription;
//     }
    
//     public void setCollateralDescription(String collateralDescription) {
//         this.collateralDescription = collateralDescription;
//     }
    
//     public String getStatus() {
//         return status;
//     }
    
//     public void setStatus(String status) {
//         this.status = status;
//     }
    
//     public UserSummary getCreatedBy() {
//         return createdBy;
//     }
    
//     public void setCreatedBy(UserSummary createdBy) {
//         this.createdBy = createdBy;
//     }
    
//     public UserSummary getReviewedBy() {
//         return reviewedBy;
//     }
    
//     public void setReviewedBy(UserSummary reviewedBy) {
//         this.reviewedBy = reviewedBy;
//     }
    
//     public UserSummary getApprovedBy() {
//         return approvedBy;
//     }
    
//     public void setApprovedBy(UserSummary approvedBy) {
//         this.approvedBy = approvedBy;
//     }
    
//     public UserSummary getDisbursedBy() {
//         return disbursedBy;
//     }
    
//     public void setDisbursedBy(UserSummary disbursedBy) {
//         this.disbursedBy = disbursedBy;
//     }
    
//     public String getReviewNotes() {
//         return reviewNotes;
//     }
    
//     public void setReviewNotes(String reviewNotes) {
//         this.reviewNotes = reviewNotes;
//     }
    
//     public String getApprovalNotes() {
//         return approvalNotes;
//     }
    
//     public void setApprovalNotes(String approvalNotes) {
//         this.approvalNotes = approvalNotes;
//     }
    
//     public String getRejectionReason() {
//         return rejectionReason;
//     }
    
//     public void setRejectionReason(String rejectionReason) {
//         this.rejectionReason = rejectionReason;
//     }
    
//     public LocalDate getDisbursementDate() {
//         return disbursementDate;
//     }
    
//     public void setDisbursementDate(LocalDate disbursementDate) {
//         this.disbursementDate = disbursementDate;
//     }
    
//     public LocalDate getDueDate() {
//         return dueDate;
//     }
    
//     public void setDueDate(LocalDate dueDate) {
//         this.dueDate = dueDate;
//     }
    
//     public LocalDateTime getCreatedAt() {
//         return createdAt;
//     }
    
//     public void setCreatedAt(LocalDateTime createdAt) {
//         this.createdAt = createdAt;
//     }
    
//     public LocalDateTime getUpdatedAt() {
//         return updatedAt;
//     }
    
//     public void setUpdatedAt(LocalDateTime updatedAt) {
//         this.updatedAt = updatedAt;
//     }
    
//     public BigDecimal getTotalInterest() {
//         return totalInterest;
//     }
    
//     public void setTotalInterest(BigDecimal totalInterest) {
//         this.totalInterest = totalInterest;
//     }
    
//     public BigDecimal getTotalAmount() {
//         return totalAmount;
//     }
    
//     public void setTotalAmount(BigDecimal totalAmount) {
//         this.totalAmount = totalAmount;
//     }
    
//     public BigDecimal getMonthlyPayment() {
//         return monthlyPayment;
//     }
    
//     public void setMonthlyPayment(BigDecimal monthlyPayment) {
//         this.monthlyPayment = monthlyPayment;
//     }
    
//     public static class CustomerSummary {
//         private Long id;
//         private String customerId;
//         private String firstName;
//         private String lastName;
//         private String email;
//         private String phone;
        
//         public CustomerSummary() {}
        
//         public CustomerSummary(com.LoanSystem.LoanSystem.entity.Customer customer) {
//             this.id = customer.getId();
//             this.customerId = customer.getCustomerId();
//             this.firstName = customer.getFirstName();
//             this.lastName = customer.getLastName();
//             this.email = customer.getEmail();
//             this.phone = customer.getPhone();
//         }
        
//         // Getters and Setters
//         public Long getId() {
//             return id;
//         }
        
//         public void setId(Long id) {
//             this.id = id;
//         }
        
//         public String getCustomerId() {
//             return customerId;
//         }
        
//         public void setCustomerId(String customerId) {
//             this.customerId = customerId;
//         }
        
//         public String getFirstName() {
//             return firstName;
//         }
        
//         public void setFirstName(String firstName) {
//             this.firstName = firstName;
//         }
        
//         public String getLastName() {
//             return lastName;
//         }
        
//         public void setLastName(String lastName) {
//             this.lastName = lastName;
//         }
        
//         public String getEmail() {
//             return email;
//         }
        
//         public void setEmail(String email) {
//             this.email = email;
//         }
        
//         public String getPhone() {
//             return phone;
//         }
        
//         public void setPhone(String phone) {
//             this.phone = phone;
//         }
        
//         public String getFullName() {
//             return firstName + " " + lastName;
//         }
//     }
    
//     public static class UserSummary {
//         private Long id;
//         private String username;
//         private String firstName;
//         private String lastName;
//         private String role;
//         private String branch;
        
//         public UserSummary() {}
        
//         public UserSummary(com.LoanSystem.LoanSystem.entity.User user) {
//             this.id = user.getId();
//             this.username = user.getUsername();
//             this.firstName = user.getFirstName();
//             this.lastName = user.getLastName();
//             this.role = user.getRole().name();
//             this.branch = user.getBranch();
//         }
        
//         // Getters and Setters
//         public Long getId() {
//             return id;
//         }
        
//         public void setId(Long id) {
//             this.id = id;
//         }
        
//         public String getUsername() {
//             return username;
//         }
        
//         public void setUsername(String username) {
//             this.username = username;
//         }
        
//         public String getFirstName() {
//             return firstName;
//         }
        
//         public void setFirstName(String firstName) {
//             this.firstName = firstName;
//         }
        
//         public String getLastName() {
//             return lastName;
//         }
        
//         public void setLastName(String lastName) {
//             this.lastName = lastName;
//         }
        
//         public String getRole() {
//             return role;
//         }
        
//         public void setRole(String role) {
//             this.role = role;
//         }
        
//         public String getBranch() {
//             return branch;
//         }
        
//         public void setBranch(String branch) {
//             this.branch = branch;
//         }
        
//         public String getFullName() {
//             return firstName + " " + lastName;
//         }
//     }
// }
package com.LoanSystem.LoanSystem.dto;

import com.LoanSystem.LoanSystem.entity.Loan;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class LoanResponse {
    
    private Long id;
    private String loanNumber;
    private CustomerSummary customer;
    private BigDecimal amount;
    private BigDecimal interestRate;
    private Integer durationMonths;
    private String purpose;
    private String collateralDescription;
    private String status;
    private UserSummary createdBy;
    private UserSummary reviewedBy;
    private UserSummary approvedBy;
    private UserSummary disbursedBy;
    private String reviewNotes;
    private String approvalNotes;
    private String rejectionReason;
    private LocalDate disbursementDate;
    private LocalDate dueDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Calculated fields
    private BigDecimal totalInterest;
    private BigDecimal totalAmount;
    private BigDecimal monthlyPayment;
    private Integer documentCount;
    
    public LoanResponse() {}
    
    public LoanResponse(Loan loan) {
        this.id = loan.getId();
        this.loanNumber = loan.getLoanNumber();
        this.customer = new CustomerSummary(loan.getCustomer());
        this.amount = loan.getAmount();
        this.interestRate = loan.getInterestRate();
        this.durationMonths = loan.getDurationMonths();
        this.purpose = loan.getPurpose();
        this.collateralDescription = loan.getCollateralDescription();
        this.status = loan.getStatus().name();
        this.createdBy = loan.getCreatedBy() != null ? new UserSummary(loan.getCreatedBy()) : null;
        this.reviewedBy = loan.getReviewedBy() != null ? new UserSummary(loan.getReviewedBy()) : null;
        this.approvedBy = loan.getApprovedBy() != null ? new UserSummary(loan.getApprovedBy()) : null;
        this.disbursedBy = loan.getDisbursedBy() != null ? new UserSummary(loan.getDisbursedBy()) : null;
        this.reviewNotes = loan.getReviewNotes();
        this.approvalNotes = loan.getApprovalNotes();
        this.rejectionReason = loan.getRejectionReason();
        this.disbursementDate = loan.getDisbursementDate();
        this.dueDate = loan.getDueDate();
        this.createdAt = loan.getCreatedAt();
        this.updatedAt = loan.getUpdatedAt();
        this.totalInterest = loan.getTotalInterest();
        this.totalAmount = loan.getTotalAmount();
        this.monthlyPayment = loan.getMonthlyPayment();
        this.documentCount = 0; // Will be set separately
    }

    public LoanResponse(Loan loan, Long documentCount) {
        this.id = loan.getId();
        this.loanNumber = loan.getLoanNumber();
        this.customer = new CustomerSummary(loan.getCustomer());
        this.amount = loan.getAmount();
        this.interestRate = loan.getInterestRate();
        this.durationMonths = loan.getDurationMonths();
        this.purpose = loan.getPurpose();
        this.collateralDescription = loan.getCollateralDescription();
        this.status = loan.getStatus().name();
        this.createdBy = loan.getCreatedBy() != null ? new UserSummary(loan.getCreatedBy()) : null;
        this.reviewedBy = loan.getReviewedBy() != null ? new UserSummary(loan.getReviewedBy()) : null;
        this.approvedBy = loan.getApprovedBy() != null ? new UserSummary(loan.getApprovedBy()) : null;
        this.disbursedBy = loan.getDisbursedBy() != null ? new UserSummary(loan.getDisbursedBy()) : null;
        this.reviewNotes = loan.getReviewNotes();
        this.approvalNotes = loan.getApprovalNotes();
        this.rejectionReason = loan.getRejectionReason();
        this.disbursementDate = loan.getDisbursementDate();
        this.dueDate = loan.getDueDate();
        this.createdAt = loan.getCreatedAt();
        this.updatedAt = loan.getUpdatedAt();
        this.totalInterest = loan.getTotalInterest();
        this.totalAmount = loan.getTotalAmount();
        this.monthlyPayment = loan.getMonthlyPayment();
        this.documentCount = documentCount != null ? documentCount.intValue() : 0;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getLoanNumber() {
        return loanNumber;
    }
    
    public void setLoanNumber(String loanNumber) {
        this.loanNumber = loanNumber;
    }
    
    public CustomerSummary getCustomer() {
        return customer;
    }
    
    public void setCustomer(CustomerSummary customer) {
        this.customer = customer;
    }
    
    public BigDecimal getAmount() {
        return amount;
    }
    
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    
    public BigDecimal getInterestRate() {
        return interestRate;
    }
    
    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }
    
    public Integer getDurationMonths() {
        return durationMonths;
    }
    
    public void setDurationMonths(Integer durationMonths) {
        this.durationMonths = durationMonths;
    }
    
    public String getPurpose() {
        return purpose;
    }
    
    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }
    
    public String getCollateralDescription() {
        return collateralDescription;
    }
    
    public void setCollateralDescription(String collateralDescription) {
        this.collateralDescription = collateralDescription;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public UserSummary getCreatedBy() {
        return createdBy;
    }
    
    public void setCreatedBy(UserSummary createdBy) {
        this.createdBy = createdBy;
    }
    
    public UserSummary getReviewedBy() {
        return reviewedBy;
    }
    
    public void setReviewedBy(UserSummary reviewedBy) {
        this.reviewedBy = reviewedBy;
    }
    
    public UserSummary getApprovedBy() {
        return approvedBy;
    }
    
    public void setApprovedBy(UserSummary approvedBy) {
        this.approvedBy = approvedBy;
    }
    
    public UserSummary getDisbursedBy() {
        return disbursedBy;
    }
    
    public void setDisbursedBy(UserSummary disbursedBy) {
        this.disbursedBy = disbursedBy;
    }
    
    public String getReviewNotes() {
        return reviewNotes;
    }
    
    public void setReviewNotes(String reviewNotes) {
        this.reviewNotes = reviewNotes;
    }
    
    public String getApprovalNotes() {
        return approvalNotes;
    }
    
    public void setApprovalNotes(String approvalNotes) {
        this.approvalNotes = approvalNotes;
    }
    
    public String getRejectionReason() {
        return rejectionReason;
    }
    
    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }
    
    public LocalDate getDisbursementDate() {
        return disbursementDate;
    }
    
    public void setDisbursementDate(LocalDate disbursementDate) {
        this.disbursementDate = disbursementDate;
    }
    
    public LocalDate getDueDate() {
        return dueDate;
    }
    
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    public BigDecimal getTotalInterest() {
        return totalInterest;
    }
    
    public void setTotalInterest(BigDecimal totalInterest) {
        this.totalInterest = totalInterest;
    }
    
    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
    
    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    public BigDecimal getMonthlyPayment() {
        return monthlyPayment;
    }
    
    public void setMonthlyPayment(BigDecimal monthlyPayment) {
        this.monthlyPayment = monthlyPayment;
    }
    
    public Integer getDocumentCount() {
        return documentCount;
    }
    
    public void setDocumentCount(Integer documentCount) {
        this.documentCount = documentCount;
    }
    
    public static class CustomerSummary {
        private Long id;
        private String customerId;
        private String firstName;
        private String lastName;
        private String email;
        private String phone;
        
        public CustomerSummary() {}
        
    public CustomerSummary(com.LoanSystem.LoanSystem.entity.Customer customer) {
    this.id = customer.getId();
    this.customerId = customer.getCustomerId();
    this.firstName = customer.getName();
    this.lastName = null; // or split name if needed
    this.email = null; // no email field in entity
    this.phone = customer.getPhoneNumber();
} 
        // Getters and Setters
        public Long getId() {
            return id;
        }
        
        public void setId(Long id) {
            this.id = id;
        }
        
        public String getCustomerId() {
            return customerId;
        }
        
        public void setCustomerId(String customerId) {
            this.customerId = customerId;
        }
        
        public String getFirstName() {
            return firstName;
        }
        
        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }
        
        public String getLastName() {
            return lastName;
        }
        
        public void setLastName(String lastName) {
            this.lastName = lastName;
        }
        
        public String getEmail() {
            return email;
        }
        
        public void setEmail(String email) {
            this.email = email;
        }
        
        public String getPhone() {
            return phone;
        }
        
        public void setPhone(String phone) {
            this.phone = phone;
        }
        
        public String getFullName() {
            return firstName + " " + lastName;
        }
    }
    
    public static class UserSummary {
        private Long id;
        private String username;
        private String firstName;
        private String lastName;
        private String role;
        private String branch;
        
        public UserSummary() {}
        
        public UserSummary(com.LoanSystem.LoanSystem.entity.User user) {
            this.id = user.getId();
            this.username = user.getUsername();
            this.firstName = user.getFirstName();
            this.lastName = user.getLastName();
            this.role = user.getRole().name();
            this.branch = user.getBranch();
        }
        
        // Getters and Setters
        public Long getId() {
            return id;
        }
        
        public void setId(Long id) {
            this.id = id;
        }
        
        public String getUsername() {
            return username;
        }
        
        public void setUsername(String username) {
            this.username = username;
        }
        
        public String getFirstName() {
            return firstName;
        }
        
        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }
        
        public String getLastName() {
            return lastName;
        }
        
        public void setLastName(String lastName) {
            this.lastName = lastName;
        }
        
        public String getRole() {
            return role;
        }
        
        public void setRole(String role) {
            this.role = role;
        }
        
        public String getBranch() {
            return branch;
        }
        
        public void setBranch(String branch) {
            this.branch = branch;
        }
        
        public String getFullName() {
            return firstName + " " + lastName;
        }
    }
}
