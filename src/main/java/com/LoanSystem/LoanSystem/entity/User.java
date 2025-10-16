package com.LoanSystem.LoanSystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "users")
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Username is required")
    @Column(unique = true, nullable = false, length = 50)
    private String username;
    
    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is required")
    @Column(unique = true, nullable = false)
    private String email;
    
    @NotBlank(message = "Password is required")
    @Column(nullable = false)
    private String password;
    
    @NotBlank(message = "First name is required")
    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;
    
    @NotBlank(message = "Last name is required")
    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;
    
    @NotNull(message = "Role is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;
    
    @Column(length = 100)
    private String branch;
    
    @Column(length = 20)
    private String phone;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserStatus status = UserStatus.ACTIVE;

    // Force change password on first login when set to true
    @Column(name = "must_change_password")
    private Boolean mustChangePassword = false;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @OneToMany(mappedBy = "createdBy", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Customer> createdCustomers;
    
    @OneToMany(mappedBy = "createdBy", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Loan> createdLoans;
    
    @OneToMany(mappedBy = "reviewedBy", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Loan> reviewedLoans;
    
    @OneToMany(mappedBy = "approvedBy", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Loan> approvedLoans;
    
    @OneToMany(mappedBy = "disbursedBy", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Loan> disbursedLoans;
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<AuditLog> auditLogs;
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Notification> notifications;
    
    public User() {}
    
    public User(String username, String email, String password, String firstName, String lastName, UserRole role) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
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
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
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
    
    public UserRole getRole() {
        return role;
    }
    
    public void setRole(UserRole role) {
        this.role = role;
    }
    
    public String getBranch() {
        return branch;
    }
    
    public void setBranch(String branch) {
        this.branch = branch;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public UserStatus getStatus() {
        return status;
    }
    
    public void setStatus(UserStatus status) {
        this.status = status;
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
    
    public List<Customer> getCreatedCustomers() {
        return createdCustomers;
    }
    
    public void setCreatedCustomers(List<Customer> createdCustomers) {
        this.createdCustomers = createdCustomers;
    }
    
    public List<Loan> getCreatedLoans() {
        return createdLoans;
    }
    
    public void setCreatedLoans(List<Loan> createdLoans) {
        this.createdLoans = createdLoans;
    }
    
    public List<Loan> getReviewedLoans() {
        return reviewedLoans;
    }
    
    public void setReviewedLoans(List<Loan> reviewedLoans) {
        this.reviewedLoans = reviewedLoans;
    }
    
    public List<Loan> getApprovedLoans() {
        return approvedLoans;
    }
    
    public void setApprovedLoans(List<Loan> approvedLoans) {
        this.approvedLoans = approvedLoans;
    }
    
    public List<Loan> getDisbursedLoans() {
        return disbursedLoans;
    }
    
    public void setDisbursedLoans(List<Loan> disbursedLoans) {
        this.disbursedLoans = disbursedLoans;
    }
    
    public List<AuditLog> getAuditLogs() {
        return auditLogs;
    }
    
    public void setAuditLogs(List<AuditLog> auditLogs) {
        this.auditLogs = auditLogs;
    }
    
    public List<Notification> getNotifications() {
        return notifications;
    }
    
    public void setNotifications(List<Notification> notifications) {
        this.notifications = notifications;
    }
    
    public Boolean getMustChangePassword() {
        return mustChangePassword;
    }
    
    public void setMustChangePassword(Boolean mustChangePassword) {
        this.mustChangePassword = mustChangePassword;
    }
    
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    public enum UserRole {
        // IT Admin - System administration and user management
        SYSTEM_ADMIN,
        
        // Customer Service Agent - Customer onboarding and loan initiation
        CSA,
        
        // Loan Processing Officer - Verification and document completeness
        LOAN_PROCESSING_OFFICER,
        
        // Credit Manager - Credit assessment, approval, and disbursement
        CREDIT_MANAGER,
        
        // Compliance/Audit Officer - Compliance review and audit
        COMPLIANCE_OFFICER,
        
        // Legacy roles (keeping for backward compatibility)
        BRANCH_MANAGER, LOAN_OFFICER
    }
    
    public enum UserStatus {
        ACTIVE, INACTIVE, SUSPENDED
    }
}
