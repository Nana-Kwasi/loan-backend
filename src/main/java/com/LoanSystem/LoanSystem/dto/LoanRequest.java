package com.LoanSystem.LoanSystem.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class LoanRequest {
    
    @NotNull(message = "Loan type is required")
    private String loanType; // personal, business, auto, mortgage, asset_backed
    
    @NotNull(message = "Customer ID is required")
    private Long customerId;
    
    @NotNull(message = "Loan amount is required")
    @DecimalMin(value = "0.01", message = "Loan amount must be greater than 0")
    private BigDecimal amount;
    
    @NotNull(message = "Interest rate is required")
    @DecimalMin(value = "0.01", message = "Interest rate must be greater than 0")
    private BigDecimal interestRate;
    
    @NotNull(message = "Duration is required")
    @Min(value = 1, message = "Duration must be at least 1 month")
    private Integer durationMonths;
    
    private String purpose;
    private String collateralDescription;
    
    // Guarantor Information
    private String guarantorName;
    private String guarantorContact;
    
    // Personal Information
    private String firstName;
    private String surname;
    private String middleName;
    private String maidenName;
    private String dateOfBirth;
    private String gender;
    private String nationality;
    private String placeOfBirth;
    private String maritalStatus;
    private Integer numberOfDependents;
    private String residentialAddress;
    private String postalAddress;
    private String landmark;
    private String residentialStatus;
    private Integer yearsAtCurrentAddress;
    
    // Identification
    private String idType;
    private String idNumber;
    private String idIssueDate;
    private String idExpiryDate;
    private String ssfNumber;
    
    // Contact Information
    private String mobileNumber;
    private String emailAddress;
    private String telephoneHome;
    private String telephoneOffice;
    
    // Employment Details
    private String employmentType;
    private String employerName;
    private String employerAddress;
    private String occupation;
    private String positionHeld;
    private Integer yearsInCurrentJob;
    private String previousEmployment;
    
    // Loan Request Details
    private BigDecimal amountRequested;
    private Integer loanDurationMonths;
    private String purposeOfLoan;
    private String customerAccountNumber;
    
    // Next of Kin / Emergency Contact
    private String contactPersonName;
    private String relationshipToApplicant;
    private String contactPersonPhone;
    
    // Financial / Income Details
    private BigDecimal grossAnnualIncome;
    private BigDecimal netMonthlyIncome;
    private BigDecimal monthlyExpenses;
    private String existingLoans;
    private BigDecimal disposableIncome;
    
    // Declaration & Consent
    private String signatureDate;
    private Boolean informationCorrect;
    private Boolean authorizationDebit;
    
    public String getLoanType() {
        return loanType;
    }
    
    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }
    
    public LoanRequest() {}
    
    // Getters and Setters
    public Long getCustomerId() {
        return customerId;
    }
    
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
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
    
    // Guarantor Information Getters and Setters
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
    
    public String getDateOfBirth() {
        return dateOfBirth;
    }
    
    public void setDateOfBirth(String dateOfBirth) {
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
    
    public String getIdIssueDate() {
        return idIssueDate;
    }
    
    public void setIdIssueDate(String idIssueDate) {
        this.idIssueDate = idIssueDate;
    }
    
    public String getIdExpiryDate() {
        return idExpiryDate;
    }
    
    public void setIdExpiryDate(String idExpiryDate) {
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
    
    // Loan Request Details Getters and Setters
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
    public String getSignatureDate() {
        return signatureDate;
    }
    
    public void setSignatureDate(String signatureDate) {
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
}
