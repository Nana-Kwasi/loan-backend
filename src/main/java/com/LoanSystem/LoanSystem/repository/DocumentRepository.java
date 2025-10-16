package com.LoanSystem.LoanSystem.repository;

import com.LoanSystem.LoanSystem.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {
    
    List<Document> findByLoan_Id(Long loanId);
    
    List<Document> findByDocumentType(Document.DocumentType documentType);
    
    @Query("SELECT COUNT(d) FROM Document d WHERE d.loan.id = :loanId")
    Long countByLoanId(@Param("loanId") Long loanId);
}
