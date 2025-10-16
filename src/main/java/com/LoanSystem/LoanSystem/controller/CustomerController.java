package com.LoanSystem.LoanSystem.controller;

import com.LoanSystem.LoanSystem.dto.CustomerRequest;
import com.LoanSystem.LoanSystem.entity.Customer;
import com.LoanSystem.LoanSystem.entity.User;
import com.LoanSystem.LoanSystem.repository.CustomerRepository;
import com.LoanSystem.LoanSystem.repository.UserRepository;
import com.LoanSystem.LoanSystem.service.AuditLogService;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CustomerController {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AuditLogService auditLogService;

    @GetMapping("/customers")
    public ResponseEntity<?> getAllCustomers(Authentication authentication) {
        User currentUser = userRepository.findByUsername(authentication.getName())
                                        .orElseThrow(() -> new RuntimeException("User not found"));
        
        System.out.println("CustomerController - User: " + currentUser.getUsername() + ", Role: " + currentUser.getRole());
        
        List<Customer> customers;
        
        switch (currentUser.getRole()) {
            case CSA:
                // CSA can see customers they created AND customers created by other CSAs in their branch
                // This allows CSAs to collaborate within their branch
                System.out.println("CSA role - fetching customers for branch: " + currentUser.getBranch());
                customers = customerRepository.findByBranch(currentUser.getBranch());
                System.out.println("Found " + customers.size() + " customers for CSA branch");
                break;
            case LOAN_PROCESSING_OFFICER:
            case CREDIT_MANAGER:
            case SYSTEM_ADMIN:
            case COMPLIANCE_OFFICER:
                // These roles can see all customers
                customers = customerRepository.findAll();
                break;
            default:
                return ResponseEntity.status(403).body("Access denied");
        }
        
        return ResponseEntity.ok(customers);
    }

    @GetMapping("/customers/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        Optional<Customer> customer = customerRepository.findById(id);
        return customer.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/customers")
    public ResponseEntity<?> createCustomer(@Valid @RequestBody CustomerRequest customerRequest, 
                                           Authentication authentication) {
        try {
            // Get current user
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));
            
            // Only CSA can create customers
            if (currentUser.getRole() != User.UserRole.CSA) {
                return ResponseEntity.status(403).body("Only CSA can create customers");
            }

            // Generate unique customer ID
            String customerId = "CUST" + System.currentTimeMillis();

            // Duplicate checks by phone and idCard
            if (customerRepository.existsByPhoneNumber(customerRequest.getPhoneNumber())) {
                return ResponseEntity.badRequest().body(Map.of("message", "Customer with this phone number already exists"));
            }
            if (customerRepository.existsByIdCard(customerRequest.getIdCard())) {
                return ResponseEntity.badRequest().body(Map.of("message", "Customer with this ID number already exists"));
            }

            Customer customer = new Customer();
            customer.setCustomerId(customerId);
            customer.setName(customerRequest.getName());
            if (customerRequest.getName() != null) {
                String[] parts = customerRequest.getName().trim().split("\\s+", 2);
                customer.setFirstName(parts[0]);
                if (parts.length > 1) customer.setLastName(parts[1]);
            }
            customer.setMaritalStatus(customerRequest.getMaritalStatus());
            customer.setEmploymentStatus(customerRequest.getEmploymentStatus());
            customer.setEmployerName(customerRequest.getEmployerName());
            customer.setDateOfBirth(customerRequest.getDateOfBirth());
            customer.setIdType(customerRequest.getIdType());
            customer.setIdCard(customerRequest.getIdCard());
            customer.setAddress(customerRequest.getAddress());
            customer.setPhoneNumber(customerRequest.getPhoneNumber());
            customer.setStatus(Customer.CustomerStatus.ACTIVE);
            customer.setCreatedBy(currentUser);
            customer.setCreatedAt(LocalDateTime.now());

            Customer savedCustomer = customerRepository.save(customer);

            // Log the action
            auditLogService.logUserAction(currentUser, "CREATE_CUSTOMER", "Customer", savedCustomer.getId());

            return ResponseEntity.ok(savedCustomer);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @PutMapping("/customers/{id}")
    public ResponseEntity<?> updateCustomer(@PathVariable Long id, 
                                                   @Valid @RequestBody CustomerRequest customerRequest,
                                                   Authentication authentication) {
        try {
            Optional<Customer> existingCustomerOpt = customerRepository.findById(id);
            if (existingCustomerOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            Customer existingCustomer = existingCustomerOpt.get();
            
            // Update fields
            existingCustomer.setName(customerRequest.getName());
            if (customerRequest.getName() != null) {
                String[] parts = customerRequest.getName().trim().split("\\s+", 2);
                existingCustomer.setFirstName(parts[0]);
                if (parts.length > 1) existingCustomer.setLastName(parts[1]); else existingCustomer.setLastName(null);
            }
            existingCustomer.setMaritalStatus(customerRequest.getMaritalStatus());
            existingCustomer.setEmploymentStatus(customerRequest.getEmploymentStatus());
            existingCustomer.setEmployerName(customerRequest.getEmployerName());
            existingCustomer.setDateOfBirth(customerRequest.getDateOfBirth());
            existingCustomer.setIdType(customerRequest.getIdType());
            existingCustomer.setIdCard(customerRequest.getIdCard());
            existingCustomer.setAddress(customerRequest.getAddress());
            existingCustomer.setPhoneNumber(customerRequest.getPhoneNumber());

            Customer updatedCustomer = customerRepository.save(existingCustomer);

            // Log the action
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));
            auditLogService.logUserAction(currentUser, "UPDATE_CUSTOMER", "Customer", updatedCustomer.getId());

            return ResponseEntity.ok(updatedCustomer);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @DeleteMapping("/customers/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id, Authentication authentication) {
        try {
            Optional<Customer> customer = customerRepository.findById(id);
            if (customer.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            customerRepository.deleteById(id);

            // Log the action
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));
            auditLogService.logUserAction(currentUser, "DELETE_CUSTOMER", "Customer", id);

            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/customers/search")
    public ResponseEntity<List<Customer>> searchCustomers(@RequestParam String query) {
        List<Customer> customers = customerRepository.findByNameContainingIgnoreCaseOrPhoneNumberContaining(
            query, query);
        return ResponseEntity.ok(customers);
    }

}