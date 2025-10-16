package com.LoanSystem.LoanSystem.controller;

import com.LoanSystem.LoanSystem.entity.User;
import com.LoanSystem.LoanSystem.entity.SystemSetting;
import com.LoanSystem.LoanSystem.entity.AuditLog;
import com.LoanSystem.LoanSystem.repository.UserRepository;
import com.LoanSystem.LoanSystem.repository.SystemSettingRepository;
import com.LoanSystem.LoanSystem.repository.AuditLogRepository;
import com.LoanSystem.LoanSystem.service.AuditLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SystemSettingRepository systemSettingRepository;

    @Autowired
    private AuditLogRepository auditLogRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuditLogService auditLogService;

    // User Management endpoints
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userRepository.findAll();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        Optional<User> user = userRepository.findById(id);
        return user.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/users")
    public ResponseEntity<?> createUser(@Valid @RequestBody UserRequest userRequest, 
                                       Authentication authentication) {
        try {
            System.out.println("Creating user with data: " + userRequest.getUsername() + ", role: " + userRequest.getRole());
            // Get current admin user
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));

            // Check if username already exists
            if (userRepository.existsByUsername(userRequest.getUsername())) {
                return ResponseEntity.badRequest().body(java.util.Map.of("message", "Username already exists"));
            }

            // Check if email already exists
            if (userRepository.existsByEmail(userRequest.getEmail())) {
                return ResponseEntity.badRequest().body(java.util.Map.of("message", "Email already exists"));
            }

            User user = new User();
            user.setUsername(userRequest.getUsername());
            user.setEmail(userRequest.getEmail());
            user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
            user.setStatus(User.UserStatus.ACTIVE);
            // Force change password on first login for temp passwords
            user.setMustChangePassword(true);
            user.setFirstName(userRequest.getFirstName());
            user.setLastName(userRequest.getLastName());
            try {
                user.setRole(User.UserRole.valueOf(userRequest.getRole()));
            } catch (IllegalArgumentException e) {
                System.err.println("Invalid role: " + userRequest.getRole());
                return ResponseEntity.badRequest().body(java.util.Map.of("message", "Invalid role: " + userRequest.getRole()));
            }
            user.setBranch(userRequest.getBranch());
            user.setPhone(userRequest.getPhone());
            try {
                user.setStatus(User.UserStatus.valueOf(userRequest.getStatus()));
            } catch (IllegalArgumentException e) {
                System.err.println("Invalid status: " + userRequest.getStatus());
                return ResponseEntity.badRequest().body(java.util.Map.of("message", "Invalid status: " + userRequest.getStatus()));
            }
            user.setCreatedAt(LocalDateTime.now());

            User savedUser = userRepository.save(user);

            // Log the action - wrap in try-catch to prevent audit logging errors from affecting user creation
            try {
                auditLogService.logUserAction(currentUser, "CREATE_USER", "User", savedUser.getId());
            } catch (Exception auditError) {
                System.err.println("Warning: Failed to log user creation action: " + auditError.getMessage());
                // Don't fail the user creation if audit logging fails
            }

            return ResponseEntity.ok(savedUser);
        } catch (org.springframework.dao.DataIntegrityViolationException e) {
            // Handle database constraint violations specifically
            if (e.getMessage().contains("duplicate key value violates unique constraint")) {
                if (e.getMessage().contains("uk6dotkott2kjsp8vw4d0m25fb7")) {
                    return ResponseEntity.badRequest().body(java.util.Map.of("message", "Email already exists"));
                } else if (e.getMessage().contains("ukr43af9ap4edm43mmtq01oddj6")) {
                    return ResponseEntity.badRequest().body(java.util.Map.of("message", "Username already exists"));
                }
            }
            System.err.println("Database constraint violation: " + e.getMessage());
            return ResponseEntity.badRequest().body(java.util.Map.of("message", "User creation failed due to data constraint violation"));
        } catch (Exception e) {
            System.err.println("Error creating user: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().body(java.util.Map.of("message", "Error creating user: " + e.getMessage()));
        }
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, 
                                          @Valid @RequestBody UserRequest userRequest,
                                          Authentication authentication) {
        try {
            Optional<User> existingUserOpt = userRepository.findById(id);
            if (existingUserOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            User existingUser = existingUserOpt.get();
            
            // Update fields
            existingUser.setUsername(userRequest.getUsername());
            existingUser.setEmail(userRequest.getEmail());
            existingUser.setFirstName(userRequest.getFirstName());
            existingUser.setLastName(userRequest.getLastName());
            existingUser.setRole(User.UserRole.valueOf(userRequest.getRole()));
            existingUser.setBranch(userRequest.getBranch());
            existingUser.setPhone(userRequest.getPhone());
            existingUser.setStatus(User.UserStatus.valueOf(userRequest.getStatus()));

            // Update password if provided
            if (userRequest.getPassword() != null && !userRequest.getPassword().isEmpty()) {
                existingUser.setPassword(passwordEncoder.encode(userRequest.getPassword()));
            }

            User updatedUser = userRepository.save(existingUser);

            // Log the action
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));
            auditLogService.logUserAction(currentUser, "UPDATE_USER", "User", updatedUser.getId());

            return ResponseEntity.ok(updatedUser);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id, Authentication authentication) {
        try {
            Optional<User> user = userRepository.findById(id);
            if (user.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            userRepository.deleteById(id);

            // Log the action
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));
            auditLogService.logUserAction(currentUser, "DELETE_USER", "User", id);

            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // System Settings endpoints
    @GetMapping("/system-settings")
    public ResponseEntity<List<SystemSetting>> getAllSystemSettings() {
        List<SystemSetting> settings = systemSettingRepository.findAll();
        return ResponseEntity.ok(settings);
    }

    @GetMapping("/system-settings/{id}")
    public ResponseEntity<SystemSetting> getSystemSettingById(@PathVariable Long id) {
        Optional<SystemSetting> setting = systemSettingRepository.findById(id);
        return setting.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/system-settings")
    public ResponseEntity<SystemSetting> createSystemSetting(@Valid @RequestBody SystemSettingRequest settingRequest,
                                                            Authentication authentication) {
        try {
            // Get current admin user
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));

            // Check if setting key already exists
            if (systemSettingRepository.existsBySettingKey(settingRequest.getSettingKey())) {
                return ResponseEntity.badRequest().build();
            }

            SystemSetting setting = new SystemSetting();
            setting.setSettingKey(settingRequest.getSettingKey());
            setting.setSettingValue(settingRequest.getSettingValue());
            setting.setDescription(settingRequest.getDescription());
            setting.setCreatedAt(LocalDateTime.now());

            SystemSetting savedSetting = systemSettingRepository.save(setting);

            // Log the action
            auditLogService.logUserAction(currentUser, "CREATE_SETTING", "SystemSetting", savedSetting.getId());

            return ResponseEntity.ok(savedSetting);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/system-settings/{id}")
    public ResponseEntity<SystemSetting> updateSystemSetting(@PathVariable Long id,
                                                            @Valid @RequestBody SystemSettingRequest settingRequest,
                                                            Authentication authentication) {
        try {
            Optional<SystemSetting> existingSettingOpt = systemSettingRepository.findById(id);
            if (existingSettingOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            SystemSetting existingSetting = existingSettingOpt.get();
            
            // Update fields
            existingSetting.setSettingValue(settingRequest.getSettingValue());
            existingSetting.setDescription(settingRequest.getDescription());

            SystemSetting updatedSetting = systemSettingRepository.save(existingSetting);

            // Log the action
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));
            auditLogService.logUserAction(currentUser, "UPDATE_SETTING", "SystemSetting", updatedSetting.getId());

            return ResponseEntity.ok(updatedSetting);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/system-settings/{id}")
    public ResponseEntity<Void> deleteSystemSetting(@PathVariable Long id, Authentication authentication) {
        try {
            Optional<SystemSetting> setting = systemSettingRepository.findById(id);
            if (setting.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            systemSettingRepository.deleteById(id);

            // Log the action
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));
            auditLogService.logUserAction(currentUser, "DELETE_SETTING", "SystemSetting", id);

            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Audit Logs endpoints
    @GetMapping("/audit-logs")
    public ResponseEntity<List<AuditLog>> getAllAuditLogs() {
        List<AuditLog> auditLogs = auditLogRepository.findAllByOrderByCreatedAtDesc();
        return ResponseEntity.ok(auditLogs);
    }

    @GetMapping("/audit-logs/{id}")
    public ResponseEntity<AuditLog> getAuditLogById(@PathVariable Long id) {
        Optional<AuditLog> auditLog = auditLogRepository.findById(id);
        return auditLog.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    // Request DTOs
    public static class UserRequest {
        private String username;
        private String email;
        private String password;
        private String firstName;
        private String lastName;
        private String role;
        private String branch;
        private String phone;
        private String status;

        // Getters and setters
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        public String getFirstName() { return firstName; }
        public void setFirstName(String firstName) { this.firstName = firstName; }
        public String getLastName() { return lastName; }
        public void setLastName(String lastName) { this.lastName = lastName; }
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
        public String getBranch() { return branch; }
        public void setBranch(String branch) { this.branch = branch; }
        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }

    public static class SystemSettingRequest {
        private String settingKey;
        private String settingValue;
        private String description;

        // Getters and setters
        public String getSettingKey() { return settingKey; }
        public void setSettingKey(String settingKey) { this.settingKey = settingKey; }
        public String getSettingValue() { return settingValue; }
        public void setSettingValue(String settingValue) { this.settingValue = settingValue; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
    }

    // Reset user password to default
    @PutMapping("/users/{userId}/reset-password")
    public ResponseEntity<?> resetUserPassword(@PathVariable Long userId, Authentication authentication) {
        try {
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));
            
            // Only SYSTEM_ADMIN can reset passwords
            if (currentUser.getRole() != User.UserRole.SYSTEM_ADMIN) {
                return ResponseEntity.status(403).body("Access denied");
            }

            Optional<User> userOpt = userRepository.findById(userId);
            if (userOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            User user = userOpt.get();
            
            // Reset password to default "password123"
            String defaultPassword = "password123";
            user.setPassword(passwordEncoder.encode(defaultPassword));
            user.setMustChangePassword(true); // Force password change on next login
            
            User savedUser = userRepository.save(user);
            
            // Log the action
            auditLogService.logUserAction(currentUser, "RESET_PASSWORD", "User", savedUser.getId());
            
            return ResponseEntity.ok(java.util.Map.of(
                "message", "Password reset successfully",
                "username", savedUser.getUsername(),
                "mustChangePassword", savedUser.getMustChangePassword()
            ));
            
        } catch (Exception e) {
            System.err.println("Error resetting password: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().body(java.util.Map.of("message", "Error resetting password: " + e.getMessage()));
        }
    }
}
