package com.LoanSystem.LoanSystem.controller;

import com.LoanSystem.LoanSystem.entity.User;
import com.LoanSystem.LoanSystem.entity.SystemSetting;
import com.LoanSystem.LoanSystem.entity.User.UserRole;
import com.LoanSystem.LoanSystem.entity.User.UserStatus;
import com.LoanSystem.LoanSystem.repository.UserRepository;
import com.LoanSystem.LoanSystem.repository.SystemSettingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/public")
public class DataSeederController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SystemSettingRepository systemSettingRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/seed-data")
    public ResponseEntity<String> seedData() {
        try {
            // Create admin user
            User admin = new User();
            admin.setUsername("admin");
            admin.setEmail("admin@loansystem.com");
            admin.setPassword(passwordEncoder.encode("password123"));
            admin.setFirstName("System");
            admin.setLastName("Administrator");
            admin.setRole(UserRole.SYSTEM_ADMIN);
            admin.setBranch("Head Office");
            admin.setPhone("+1234567890");
            admin.setStatus(UserStatus.ACTIVE);
            admin.setCreatedAt(LocalDateTime.now());
            userRepository.save(admin);

            // Create other demo users
            List<User> demoUsers = Arrays.asList(
                createUser("credit.manager", "credit.manager@loansystem.com", "Mark", "Johnson", UserRole.CREDIT_MANAGER, "Main Branch", "+1234567891"),
                createUser("branch.manager", "branch.manager@loansystem.com", "Sarah", "Williams", UserRole.BRANCH_MANAGER, "Main Branch", "+1234567892"),
                createUser("loan.officer", "loan.officer@loansystem.com", "Linda", "Brown", UserRole.LOAN_OFFICER, "Main Branch", "+1234567893"),
                createUser("csa.alice", "csa.alice@loansystem.com", "Alice", "Davis", UserRole.CSA, "Main Branch", "+1234567894"),
                createUser("compliance.officer", "compliance.officer@loansystem.com", "Thomas", "Wilson", UserRole.COMPLIANCE_OFFICER, "Head Office", "+1234567895")
            );

            for (User user : demoUsers) {
                userRepository.save(user);
            }

            // Create system settings
            List<SystemSetting> settings = Arrays.asList(
                createSetting("default_interest_rate", "12.5", "Default annual interest rate for loans"),
                createSetting("max_loan_amount", "1000000", "Maximum loan amount allowed"),
                createSetting("min_loan_amount", "10000", "Minimum loan amount allowed"),
                createSetting("branch_approval_limit", "500000", "Maximum amount branch manager can approve"),
                createSetting("loan_processing_fee", "2.5", "Processing fee percentage"),
                createSetting("late_payment_penalty", "5.0", "Late payment penalty percentage per month")
            );

            for (SystemSetting setting : settings) {
                systemSettingRepository.save(setting);
            }

            return ResponseEntity.ok("Data seeded successfully! Demo users created with password: password123");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error seeding data: " + e.getMessage());
        }
    }

    private User createUser(String username, String email, String firstName, String lastName, UserRole role, String branch, String phone) {
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode("password123"));
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setRole(role);
        user.setBranch(branch);
        user.setPhone(phone);
        user.setStatus(UserStatus.ACTIVE);
        user.setCreatedAt(LocalDateTime.now());
        return user;
    }

    private SystemSetting createSetting(String key, String value, String description) {
        SystemSetting setting = new SystemSetting();
        setting.setSettingKey(key);
        setting.setSettingValue(value);
        setting.setDescription(description);
        setting.setCreatedAt(LocalDateTime.now());
        return setting;
    }
}
