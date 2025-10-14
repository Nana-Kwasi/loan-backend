package com.LoanSystem.LoanSystem.repository;

import com.LoanSystem.LoanSystem.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    
    List<Notification> findByUser_Id(Long userId);
    
    List<Notification> findByLoan_Id(Long loanId);
    
    List<Notification> findByCustomer_Id(Long customerId);
    
    List<Notification> findByStatus(Notification.NotificationStatus status);
    
    List<Notification> findByType(String type);
    
    @Query("SELECT n FROM Notification n WHERE n.user.id = :userId AND n.status = 'UNREAD'")
    List<Notification> findUnreadByUser(@Param("userId") Long userId);
    
    @Query("SELECT COUNT(n) FROM Notification n WHERE n.user.id = :userId AND n.status = 'UNREAD'")
    Long countUnreadByUser(@Param("userId") Long userId);
    
    @Query("SELECT n FROM Notification n WHERE n.status = 'UNREAD' ORDER BY n.createdAt DESC")
    List<Notification> findAllUnreadOrderByCreatedAtDesc();
}
