package com.LoanSystem.LoanSystem.service;

import com.LoanSystem.LoanSystem.entity.Customer;
import com.LoanSystem.LoanSystem.entity.Loan;
import com.LoanSystem.LoanSystem.entity.Notification;
import com.LoanSystem.LoanSystem.entity.User;
import com.LoanSystem.LoanSystem.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class NotificationService {
    
    @Autowired
    private NotificationRepository notificationRepository;
    
    public Notification createNotification(String type, String title, String message, 
                                         Loan loan, Customer customer, User user) {
        Notification notification = new Notification();
        notification.setType(type);
        notification.setTitle(title);
        notification.setMessage(message);
        notification.setLoan(loan);
        notification.setCustomer(customer);
        notification.setUser(user);
        notification.setStatus(Notification.NotificationStatus.UNREAD);
        
        return notificationRepository.save(notification);
    }
    
    public List<Notification> getUserNotifications(Long userId) {
        return notificationRepository.findByUser_Id(userId);
    }
    
    public List<Notification> getUnreadUserNotifications(Long userId) {
        return notificationRepository.findUnreadByUser(userId);
    }
    
    public Long getUnreadNotificationCount(Long userId) {
        return notificationRepository.countUnreadByUser(userId);
    }
    
    public Notification markAsRead(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification not found"));
        
        notification.setStatus(Notification.NotificationStatus.READ);
        return notificationRepository.save(notification);
    }
    
    public List<Notification> getAllUnreadNotifications() {
        return notificationRepository.findAllUnreadOrderByCreatedAtDesc();
    }
}
