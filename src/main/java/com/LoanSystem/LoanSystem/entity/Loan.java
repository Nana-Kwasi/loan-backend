package com.LoanSystem.LoanSystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "loans")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Loan {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Loan number is required")
    @Column(name = "loan_number", unique = true, nullable = false, length = 20)
    private String loanNumber;
    
    @NotNull(message = "Customer is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;
    
    @NotNull(message = "Loan amount is required")
    @DecimalMin(value = "0.01", message = "Loan amount must be greater than 0")
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;
    
    @NotNull(message = "Interest rate is required")
    @DecimalMin(value = "0.01", message = "Interest rate must be greater than 0")
    @Column(name = "interest_rate", nullable = false, precision = 5, scale = 2)
    private BigDecimal interestRate;
    
    @NotNull(message = "Duration is required")
    @Min(value = 1, message = "Duration must be at least 1 month")
    @Column(name = "duration_months", nullable = false)
    private Integer durationMonths;
    
    @Column(length = 200)
    private String purpose;
    
    @Column(name = "collateral_description", columnDefinition = "TEXT")
    private String collateralDescription;
    
    @Column(name = "loan_type", length = 50)
    private String loanType;
    
    @Column(name = "guarantor_name", length = 200)
    private String guarantorName;
    
    @Column(name = "guarantor_contact", length = 50)
    private String guarantorContact;
    
    // Personal Information
    @Column(name = "first_name", length = 100)
    private String firstName;
    
    @Column(name = "surname", length = 100)
    private String surname;
    
    @Column(name = "middle_name", length = 100)
    private String middleName;
    
    @Column(name = "maiden_name", length = 100)
    private String maidenName;
    
    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;
    
    @Column(name = "gender", length = 20)
    private String gender;
    
    @Column(name = "nationality", length = 50)
    private String nationality;
    
    @Column(name = "place_of_birth", length = 100)
    private String placeOfBirth;
    
    @Column(name = "marital_status", length = 20)
    private String maritalStatus;
    
    @Column(name = "number_of_dependents")
    private Integer numberOfDependents;
    
    @Column(name = "residential_address", columnDefinition = "TEXT")
    private String residentialAddress;
    
    @Column(name = "postal_address", columnDefinition = "TEXT")
    private String postalAddress;
    
    @Column(name = "landmark", length = 200)
    private String landmark;
    
    @Column(name = "residential_status", length = 50)
    private String residentialStatus;
    
    @Column(name = "years_at_current_address")
    private Integer yearsAtCurrentAddress;
    
    // Identification
    @Column(name = "id_type", length = 50)
    private String idType;
    
    @Column(name = "id_number", length = 50)
    private String idNumber;
    
    @Column(name = "id_issue_date")
    private LocalDate idIssueDate;
    
    @Column(name = "id_expiry_date")
    private LocalDate idExpiryDate;
    
    @Column(name = "ssf_number", length = 50)
    private String ssfNumber;
    
    // Contact Information
    @Column(name = "mobile_number", length = 20)
    private String mobileNumber;
    
    @Column(name = "email_address", length = 100)
    private String emailAddress;
    
    @Column(name = "telephone_home", length = 20)
    private String telephoneHome;
    
    @Column(name = "telephone_office", length = 20)
    private String telephoneOffice;
    
    // Employment Details
    @Column(name = "employment_type", length = 50)
    private String employmentType;
    
    @Column(name = "employer_name", length = 200)
    private String employerName;
    
    @Column(name = "employer_address", columnDefinition = "TEXT")
    private String employerAddress;
    
    @Column(name = "occupation", length = 100)
    private String occupation;
    
    @Column(name = "position_held", length = 100)
    private String positionHeld;
    
    @Column(name = "years_in_current_job")
    private Integer yearsInCurrentJob;
    
    @Column(name = "previous_employment", columnDefinition = "TEXT")
    private String previousEmployment;
    
    // Loan Request
    @Column(name = "amount_requested", precision = 15, scale = 2)
    private BigDecimal amountRequested;
    
    @Column(name = "loan_duration_months")
    private Integer loanDurationMonths;
    
    @Column(name = "purpose_of_loan", columnDefinition = "TEXT")
    private String purposeOfLoan;
    
    @Column(name = "customer_account_number", length = 50)
    private String customerAccountNumber;
    
    // Next of Kin / Emergency Contact
    @Column(name = "contact_person_name", length = 200)
    private String contactPersonName;
    
    @Column(name = "relationship_to_applicant", length = 50)
    private String relationshipToApplicant;
    
    @Column(name = "contact_person_phone", length = 20)
    private String contactPersonPhone;
    
    // Financial / Income Details
    @Column(name = "gross_annual_income", precision = 15, scale = 2)
    private BigDecimal grossAnnualIncome;
    
    @Column(name = "net_monthly_income", precision = 15, scale = 2)
    private BigDecimal netMonthlyIncome;
    
    @Column(name = "monthly_expenses", precision = 15, scale = 2)
    private BigDecimal monthlyExpenses;
    
    @Column(name = "existing_loans", columnDefinition = "TEXT")
    private String existingLoans;
    
    @Column(name = "disposable_income", precision = 15, scale = 2)
    private BigDecimal disposableIncome;
    
    // Declaration & Consent
    @Column(name = "signature_date")
    private LocalDate signatureDate;
    
    @Column(name = "information_correct", columnDefinition = "BOOLEAN DEFAULT FALSE")
    private Boolean informationCorrect = false;
    
    @Column(name = "authorization_debit", columnDefinition = "BOOLEAN DEFAULT FALSE")
    private Boolean authorizationDebit = false;
    
    @Column(name = "application_date")
    private LocalDateTime applicationDate;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LoanStatus status = LoanStatus.PENDING;
    
    @NotNull(message = "Created by user is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", nullable = false)
    @JsonIgnore
    private User createdBy;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reviewed_by")
    @JsonIgnore
    private User reviewedBy;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "approved_by")
    @JsonIgnore
    private User approvedBy;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "disbursed_by")
    @JsonIgnore
    private User disbursedBy;
    
    @Column(name = "review_notes", columnDefinition = "TEXT")
    private String reviewNotes;
    
    @Column(name = "approval_notes", columnDefinition = "TEXT")
    private String approvalNotes;
    
    @Column(name = "rejection_reason", columnDefinition = "TEXT")
    private String rejectionReason;
    
    @Column(name = "disbursement_date")
    private LocalDate disbursementDate;
    
    @Column(name = "due_date")
    private LocalDate dueDate;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Document> documents;
    
    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Notification> notifications;
    
    public Loan() {}
    
    public Loan(String loanNumber, Customer customer, BigDecimal amount, BigDecimal interestRate, 
                Integer durationMonths, User createdBy) {
        this.loanNumber = loanNumber;
        this.customer = customer;
        this.amount = amount;
        this.interestRate = interestRate;
        this.durationMonths = durationMonths;
        this.createdBy = createdBy;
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
    
    public Customer getCustomer() {
        return customer;
    }
    
    public void setCustomer(Customer customer) {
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
    
    public String getLoanType() {
        return loanType;
    }
    
    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }
    
    public String getGuarantorName() {
        return guarantorName;
    }
    
    public void setGuarantorName(String guarantorName) {
        this.guarantorName = guarantorName;
    }
    
    public String getGuarantorContact() {
        return guarantorContact;
    }
    
    public void setGuarantorContact(String guarantorContact) {
        this.guarantorContact = guarantorContact;
    }
    
    // Personal Information Getters and Setters
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getSurname() {
        return surname;
    }
    
    public void setSurname(String surname) {
        this.surname = surname;
    }
    
    public String getMiddleName() {
        return middleName;
    }
    
    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }
    
    public String getMaidenName() {
        return maidenName;
    }
    
    public void setMaidenName(String maidenName) {
        this.maidenName = maidenName;
    }
    
    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }
    
    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
    
    public String getGender() {
        return gender;
    }
    
    public void setGender(String gender) {
        this.gender = gender;
    }
    
    public String getNationality() {
        return nationality;
    }
    
    public void setNationality(String nationality) {
        this.nationality = nationality;
    }
    
    public String getPlaceOfBirth() {
        return placeOfBirth;
    }
    
    public void setPlaceOfBirth(String placeOfBirth) {
        this.placeOfBirth = placeOfBirth;
    }
    
    public String getMaritalStatus() {
        return maritalStatus;
    }
    
    public void setMaritalStatus(String maritalStatus) {
        this.maritalStatus = maritalStatus;
    }
    
    public Integer getNumberOfDependents() {
        return numberOfDependents;
    }
    
    public void setNumberOfDependents(Integer numberOfDependents) {
        this.numberOfDependents = numberOfDependents;
    }
    
    public String getResidentialAddress() {
        return residentialAddress;
    }
    
    public void setResidentialAddress(String residentialAddress) {
        this.residentialAddress = residentialAddress;
    }
    
    public String getPostalAddress() {
        return postalAddress;
    }
    
    public void setPostalAddress(String postalAddress) {
        this.postalAddress = postalAddress;
    }
    
    public String getLandmark() {
        return landmark;
    }
    
    public void setLandmark(String landmark) {
        this.landmark = landmark;
    }
    
    public String getResidentialStatus() {
        return residentialStatus;
    }
    
    public void setResidentialStatus(String residentialStatus) {
        this.residentialStatus = residentialStatus;
    }
    
    public Integer getYearsAtCurrentAddress() {
        return yearsAtCurrentAddress;
    }
    
    public void setYearsAtCurrentAddress(Integer yearsAtCurrentAddress) {
        this.yearsAtCurrentAddress = yearsAtCurrentAddress;
    }
    
    // Identification Getters and Setters
    public String getIdType() {
        return idType;
    }
    
    public void setIdType(String idType) {
        this.idType = idType;
    }
    
    public String getIdNumber() {
        return idNumber;
    }
    
    public void setIdNumber(String idNumber) {
        this.idNumber = idNumber;
    }
    
    public LocalDate getIdIssueDate() {
        return idIssueDate;
    }
    
    public void setIdIssueDate(LocalDate idIssueDate) {
        this.idIssueDate = idIssueDate;
    }
    
    public LocalDate getIdExpiryDate() {
        return idExpiryDate;
    }
    
    public void setIdExpiryDate(LocalDate idExpiryDate) {
        this.idExpiryDate = idExpiryDate;
    }
    
    public String getSsfNumber() {
        return ssfNumber;
    }
    
    public void setSsfNumber(String ssfNumber) {
        this.ssfNumber = ssfNumber;
    }
    
    // Contact Information Getters and Setters
    public String getMobileNumber() {
        return mobileNumber;
    }
    
    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }
    
    public String getEmailAddress() {
        return emailAddress;
    }
    
    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }
    
    public String getTelephoneHome() {
        return telephoneHome;
    }
    
    public void setTelephoneHome(String telephoneHome) {
        this.telephoneHome = telephoneHome;
    }
    
    public String getTelephoneOffice() {
        return telephoneOffice;
    }
    
    public void setTelephoneOffice(String telephoneOffice) {
        this.telephoneOffice = telephoneOffice;
    }
    
    // Employment Details Getters and Setters
    public String getEmploymentType() {
        return employmentType;
    }
    
    public void setEmploymentType(String employmentType) {
        this.employmentType = employmentType;
    }
    
    public String getEmployerName() {
        return employerName;
    }
    
    public void setEmployerName(String employerName) {
        this.employerName = employerName;
    }
    
    public String getEmployerAddress() {
        return employerAddress;
    }
    
    public void setEmployerAddress(String employerAddress) {
        this.employerAddress = employerAddress;
    }
    
    public String getOccupation() {
        return occupation;
    }
    
    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }
    
    public String getPositionHeld() {
        return positionHeld;
    }
    
    public void setPositionHeld(String positionHeld) {
        this.positionHeld = positionHeld;
    }
    
    public Integer getYearsInCurrentJob() {
        return yearsInCurrentJob;
    }
    
    public void setYearsInCurrentJob(Integer yearsInCurrentJob) {
        this.yearsInCurrentJob = yearsInCurrentJob;
    }
    
    public String getPreviousEmployment() {
        return previousEmployment;
    }
    
    public void setPreviousEmployment(String previousEmployment) {
        this.previousEmployment = previousEmployment;
    }
    
    // Loan Request Getters and Setters
    public BigDecimal getAmountRequested() {
        return amountRequested;
    }
    
    public void setAmountRequested(BigDecimal amountRequested) {
        this.amountRequested = amountRequested;
    }
    
    public Integer getLoanDurationMonths() {
        return loanDurationMonths;
    }
    
    public void setLoanDurationMonths(Integer loanDurationMonths) {
        this.loanDurationMonths = loanDurationMonths;
    }
    
    public String getPurposeOfLoan() {
        return purposeOfLoan;
    }
    
    public void setPurposeOfLoan(String purposeOfLoan) {
        this.purposeOfLoan = purposeOfLoan;
    }
    
    public String getCustomerAccountNumber() {
        return customerAccountNumber;
    }
    
    public void setCustomerAccountNumber(String customerAccountNumber) {
        this.customerAccountNumber = customerAccountNumber;
    }
    
    // Next of Kin Getters and Setters
    public String getContactPersonName() {
        return contactPersonName;
    }
    
    public void setContactPersonName(String contactPersonName) {
        this.contactPersonName = contactPersonName;
    }
    
    public String getRelationshipToApplicant() {
        return relationshipToApplicant;
    }
    
    public void setRelationshipToApplicant(String relationshipToApplicant) {
        this.relationshipToApplicant = relationshipToApplicant;
    }
    
    public String getContactPersonPhone() {
        return contactPersonPhone;
    }
    
    public void setContactPersonPhone(String contactPersonPhone) {
        this.contactPersonPhone = contactPersonPhone;
    }
    
    // Financial Details Getters and Setters
    public BigDecimal getGrossAnnualIncome() {
        return grossAnnualIncome;
    }
    
    public void setGrossAnnualIncome(BigDecimal grossAnnualIncome) {
        this.grossAnnualIncome = grossAnnualIncome;
    }
    
    public BigDecimal getNetMonthlyIncome() {
        return netMonthlyIncome;
    }
    
    public void setNetMonthlyIncome(BigDecimal netMonthlyIncome) {
        this.netMonthlyIncome = netMonthlyIncome;
    }
    
    public BigDecimal getMonthlyExpenses() {
        return monthlyExpenses;
    }
    
    public void setMonthlyExpenses(BigDecimal monthlyExpenses) {
        this.monthlyExpenses = monthlyExpenses;
    }
    
    public String getExistingLoans() {
        return existingLoans;
    }
    
    public void setExistingLoans(String existingLoans) {
        this.existingLoans = existingLoans;
    }
    
    public BigDecimal getDisposableIncome() {
        return disposableIncome;
    }
    
    public void setDisposableIncome(BigDecimal disposableIncome) {
        this.disposableIncome = disposableIncome;
    }
    
    // Declaration & Consent Getters and Setters
    public LocalDate getSignatureDate() {
        return signatureDate;
    }
    
    public void setSignatureDate(LocalDate signatureDate) {
        this.signatureDate = signatureDate;
    }
    
    public Boolean getInformationCorrect() {
        return informationCorrect;
    }
    
    public void setInformationCorrect(Boolean informationCorrect) {
        this.informationCorrect = informationCorrect;
    }
    
    public Boolean getAuthorizationDebit() {
        return authorizationDebit;
    }
    
    public void setAuthorizationDebit(Boolean authorizationDebit) {
        this.authorizationDebit = authorizationDebit;
    }
    
    public LocalDateTime getApplicationDate() {
        return applicationDate;
    }
    
    public void setApplicationDate(LocalDateTime applicationDate) {
        this.applicationDate = applicationDate;
    }
    
    public LoanStatus getStatus() {
        return status;
    }
    
    public void setStatus(LoanStatus status) {
        this.status = status;
    }
    
    public User getCreatedBy() {
        return createdBy;
    }
    
    public void setCreatedBy(User createdBy) {
        this.createdBy = createdBy;
    }
    
    public User getReviewedBy() {
        return reviewedBy;
    }
    
    public void setReviewedBy(User reviewedBy) {
        this.reviewedBy = reviewedBy;
    }
    
    public User getApprovedBy() {
        return approvedBy;
    }
    
    public void setApprovedBy(User approvedBy) {
        this.approvedBy = approvedBy;
    }
    
    public User getDisbursedBy() {
        return disbursedBy;
    }
    
    public void setDisbursedBy(User disbursedBy) {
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
    
    public List<Document> getDocuments() {
        return documents;
    }
    
    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }
    
    public List<Notification> getNotifications() {
        return notifications;
    }
    
    public void setNotifications(List<Notification> notifications) {
        this.notifications = notifications;
    }
    
    public BigDecimal getTotalInterest() {
        // Calculate annual interest: Principal × Rate × Time (in years)
        BigDecimal durationYears = new BigDecimal(durationMonths).divide(new BigDecimal("12"), 4, java.math.RoundingMode.HALF_UP);
        return amount.multiply(interestRate.divide(new BigDecimal("100")))
                     .multiply(durationYears)
                     .setScale(2, java.math.RoundingMode.HALF_UP);
    }
    
    public BigDecimal getTotalAmount() {
        return amount.add(getTotalInterest());
    }
    
    public BigDecimal getMonthlyPayment() {
        return getTotalAmount().divide(new BigDecimal(durationMonths), 2, java.math.RoundingMode.HALF_UP);
    }
    
    public enum LoanStatus {
        PENDING, VERIFIED, APPROVED, REJECTED, DISBURSED, ACTIVE, COMPLETED, DEFAULTED
    }
}
