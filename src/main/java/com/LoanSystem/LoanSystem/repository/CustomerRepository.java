package com.LoanSystem.LoanSystem.repository;

import com.LoanSystem.LoanSystem.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    
    Optional<Customer> findByCustomerId(String customerId);
    
    Optional<Customer> findByPhone(String phone);
    
    Optional<Customer> findByIdNumber(String idNumber);
    
    List<Customer> findByCreatedBy_Id(Long createdById);
    
    List<Customer> findByStatus(Customer.CustomerStatus status);
    
    @Query("SELECT c FROM Customer c WHERE " +
           "LOWER(c.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(c.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "c.phone LIKE CONCAT('%', :searchTerm, '%') OR " +
           "c.customerId LIKE CONCAT('%', :searchTerm, '%')")
    List<Customer> findBySearchTerm(@Param("searchTerm") String searchTerm);
    
    @Query("SELECT c FROM Customer c WHERE c.createdBy.branch = :branch")
    List<Customer> findByBranch(@Param("branch") String branch);
    
    boolean existsByCustomerId(String customerId);
    
    boolean existsByPhone(String phone);
    
    boolean existsByIdNumber(String idNumber);
    
    List<Customer> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrPhoneContaining(
        String firstName, String lastName, String phone);
}
