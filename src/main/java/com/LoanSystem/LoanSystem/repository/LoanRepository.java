package com.LoanSystem.LoanSystem.repository;

import com.LoanSystem.LoanSystem.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {
    
    Optional<Loan> findByLoanNumber(String loanNumber);
    
    List<Loan> findByCustomer_Id(Long customerId);
    
    List<Loan> findByStatus(Loan.LoanStatus status);
    
    List<Loan> findByCreatedBy_Id(Long createdById);
    
    List<Loan> findByReviewedBy_Id(Long reviewedById);
    
    List<Loan> findByApprovedBy_Id(Long approvedById);
    
    List<Loan> findByDisbursedBy_Id(Long disbursedById);
    
    @Query("SELECT l FROM Loan l WHERE l.createdBy.branch = :branch")
    List<Loan> findByBranch(@Param("branch") String branch);
    
    @Query("SELECT l FROM Loan l WHERE l.status = :status AND l.createdBy.branch = :branch")
    List<Loan> findByStatusAndBranch(@Param("status") Loan.LoanStatus status, @Param("branch") String branch);
    
    @Query("SELECT l FROM Loan l WHERE l.createdAt >= :startDate AND l.createdAt <= :endDate")
    List<Loan> findByCreatedAtBetween(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
    
    @Query("SELECT COUNT(l) FROM Loan l WHERE l.status = :status")
    Long countByStatus(@Param("status") Loan.LoanStatus status);
    
    @Query("SELECT SUM(l.amount) FROM Loan l WHERE l.status = :status")
    Double sumAmountByStatus(@Param("status") Loan.LoanStatus status);
    
    @Query("SELECT l FROM Loan l WHERE l.dueDate <= :date AND l.status = 'ACTIVE'")
    List<Loan> findOverdueLoans(@Param("date") LocalDate date);
    
    boolean existsByLoanNumber(String loanNumber);
}
