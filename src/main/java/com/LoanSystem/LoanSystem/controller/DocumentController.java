package com.LoanSystem.LoanSystem.controller;

import com.LoanSystem.LoanSystem.entity.Document;
import com.LoanSystem.LoanSystem.entity.Loan;
import com.LoanSystem.LoanSystem.entity.User;
import com.LoanSystem.LoanSystem.repository.DocumentRepository;
import com.LoanSystem.LoanSystem.repository.LoanRepository;
import com.LoanSystem.LoanSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class DocumentController {

    @Autowired
    private DocumentRepository documentRepository;

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private UserRepository userRepository;

    // Get all documents for a specific loan
    @GetMapping("/loans/{loanId}/documents")
    public ResponseEntity<?> getLoanDocuments(@PathVariable Long loanId, Authentication authentication) {
        try {
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));
            
            // Check if loan exists
            Optional<Loan> loanOpt = loanRepository.findById(loanId);
            if (loanOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            Loan loan = loanOpt.get();
            
            // Branch-based access control - check if user can access this loan
            if (!canAccessLoan(currentUser, loan)) {
                return ResponseEntity.status(403).body("Access denied: You can only view documents for loans in your branch");
            }

            // Get documents for the loan
            List<Document> documents = documentRepository.findByLoan_Id(loanId);
            
            return ResponseEntity.ok(documents);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error retrieving documents: " + e.getMessage());
        }
    }

    // Download a specific document
    @GetMapping("/documents/{documentId}/download")
    public ResponseEntity<Resource> downloadDocument(@PathVariable Long documentId, Authentication authentication) {
        try {
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));
            
            Optional<Document> documentOpt = documentRepository.findById(documentId);
            if (documentOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            Document document = documentOpt.get();
            
            // Branch-based access control
            if (!canAccessLoan(currentUser, document.getLoan())) {
                return ResponseEntity.status(403).build();
            }

            // Create file resource
            File file = new File(document.getFilePath());
            if (!file.exists()) {
                return ResponseEntity.notFound().build();
            }

            Resource resource = new FileSystemResource(file);
            
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + document.getFileName() + "\"")
                    .body(resource);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // View a specific document (for in-app viewing)
    @GetMapping("/documents/{documentId}/view")
    public ResponseEntity<Resource> viewDocument(@PathVariable Long documentId, Authentication authentication) {
        try {
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));
            
            Optional<Document> documentOpt = documentRepository.findById(documentId);
            if (documentOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            Document document = documentOpt.get();
            
            // Branch-based access control
            if (!canAccessLoan(currentUser, document.getLoan())) {
                return ResponseEntity.status(403).build();
            }

            // Create file resource
            File file = new File(document.getFilePath());
            if (!file.exists()) {
                return ResponseEntity.notFound().build();
            }

            Resource resource = new FileSystemResource(file);
            
            // Determine content type based on file extension
            String contentType = getContentType(document.getFileName());
            
            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + document.getFileName() + "\"")
                    .body(resource);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Helper method to check if user can access a loan based on branch
    private boolean canAccessLoan(User user, Loan loan) {
        // System Admin and Compliance Officer can access all loans
        if (user.getRole() == User.UserRole.SYSTEM_ADMIN || 
            user.getRole() == User.UserRole.COMPLIANCE_OFFICER) {
            return true;
        }
        
        // CSA, Loan Processing Officer, and Credit Manager can only access loans from their branch
        // Branch is determined by the user who created the loan
        return loan.getCreatedBy() != null && 
               loan.getCreatedBy().getBranch() != null && 
               loan.getCreatedBy().getBranch().equals(user.getBranch());
    }

    // Helper method to determine content type based on file extension
    private String getContentType(String fileName) {
        String extension = fileName.substring(fileName.lastIndexOf('.') + 1).toLowerCase();
        switch (extension) {
            case "pdf":
                return "application/pdf";
            case "jpg":
            case "jpeg":
                return "image/jpeg";
            case "png":
                return "image/png";
            case "doc":
                return "application/msword";
            case "docx":
                return "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
            default:
                return "application/octet-stream";
        }
    }
}