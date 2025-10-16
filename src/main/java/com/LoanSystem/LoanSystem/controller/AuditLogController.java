package com.LoanSystem.LoanSystem.controller;

import com.LoanSystem.LoanSystem.entity.AuditLog;
import com.LoanSystem.LoanSystem.entity.User;
import com.LoanSystem.LoanSystem.repository.AuditLogRepository;
import com.LoanSystem.LoanSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/audit-logs")
@CrossOrigin(origins = "*")
public class AuditLogController {

    @Autowired
    private AuditLogRepository auditLogRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public ResponseEntity<?> getAuditLogs(Authentication authentication) {
        System.out.println("=== GET AUDIT LOGS ENDPOINT CALLED ===");
        User currentUser = userRepository.findByUsername(authentication.getName())
                                        .orElseThrow(() -> new RuntimeException("User not found"));
        
        System.out.println("AuditLogController - User: " + currentUser.getUsername() + ", Role: " + currentUser.getRole());
        
        // Only SYSTEM_ADMIN and COMPLIANCE_OFFICER can access audit logs
        if (currentUser.getRole() != User.UserRole.SYSTEM_ADMIN && 
            currentUser.getRole() != User.UserRole.COMPLIANCE_OFFICER) {
            System.out.println("Access denied for role: " + currentUser.getRole());
            return ResponseEntity.status(403).body("Access denied");
        }

        List<AuditLog> auditLogs = auditLogRepository.findAllByOrderByCreatedAtDesc();
        System.out.println("Found " + auditLogs.size() + " audit logs");
        
        System.out.println("=== GET AUDIT LOGS SUCCESS ===");
        return ResponseEntity.ok(auditLogs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuditLog> getAuditLogById(@PathVariable Long id, Authentication authentication) {
        User currentUser = userRepository.findByUsername(authentication.getName())
                                        .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Only SYSTEM_ADMIN and COMPLIANCE_OFFICER can access audit logs
        if (currentUser.getRole() != User.UserRole.SYSTEM_ADMIN && 
            currentUser.getRole() != User.UserRole.COMPLIANCE_OFFICER) {
            return ResponseEntity.status(403).build();
        }

        return auditLogRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
