package com.LoanSystem.LoanSystem.service;

import com.LoanSystem.LoanSystem.entity.AuditLog;
import com.LoanSystem.LoanSystem.entity.User;
import com.LoanSystem.LoanSystem.repository.AuditLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuditLogService {
    
    @Autowired
    private AuditLogRepository auditLogRepository;
    
    public void logUserAction(User user, String action, String entityType, Long entityId, 
                             String oldValues, String newValues, String ipAddress, String userAgent) {
        AuditLog auditLog = new AuditLog(user, action, entityType, entityId);
        
        // Only set JSONB fields if they have valid JSON content
        if (oldValues != null && !oldValues.trim().isEmpty()) {
            auditLog.setOldValues(oldValues);
        }
        if (newValues != null && !newValues.trim().isEmpty()) {
            auditLog.setNewValues(newValues);
        }
        
        auditLog.setIpAddress(ipAddress);
        auditLog.setUserAgent(userAgent);
        
        auditLogRepository.save(auditLog);
    }
    
    public void logUserAction(User user, String action, String entityType, Long entityId) {
        logUserAction(user, action, entityType, entityId, null, null, null, null);
    }
    
    public void logUserAction(User user, String action, String entityType, Long entityId, String newValues) {
        logUserAction(user, action, entityType, entityId, null, newValues, null, null);
    }
}
