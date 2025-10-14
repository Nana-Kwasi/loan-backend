package com.LoanSystem.LoanSystem.controller;

import com.LoanSystem.LoanSystem.entity.Customer;
import com.LoanSystem.LoanSystem.entity.User;
import com.LoanSystem.LoanSystem.repository.CustomerRepository;
import com.LoanSystem.LoanSystem.repository.UserRepository;
import com.LoanSystem.LoanSystem.service.AuditLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/csa")
@CrossOrigin(origins = "*")
public class CustomerController {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AuditLogService auditLogService;

    @GetMapping("/customers")
    public ResponseEntity<List<Customer>> getAllCustomers() {
        List<Customer> customers = customerRepository.findAll();
        return ResponseEntity.ok(customers);
    }

    @GetMapping("/customers/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        Optional<Customer> customer = customerRepository.findById(id);
        return customer.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/customers")
    public ResponseEntity<Customer> createCustomer(@Valid @RequestBody CustomerRequest customerRequest, 
                                                   Authentication authentication) {
        try {
            // Get current user
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));

            // Generate unique customer ID
            String customerId = "CUST" + System.currentTimeMillis();

            Customer customer = new Customer();
            customer.setCustomerId(customerId);
            customer.setFirstName(customerRequest.getFirstName());
            customer.setLastName(customerRequest.getLastName());
                customer.setEmail(customerRequest.getEmail());
                customer.setPhone(customerRequest.getPhone());
                customer.setIdNumber(customerRequest.getIdNumber());
                customer.setDateOfBirth(customerRequest.getDateOfBirth());
                customer.setGender(customerRequest.getGender());
                customer.setMaritalStatus(customerRequest.getMaritalStatus());
                customer.setAddress(customerRequest.getAddress());
                customer.setCity(customerRequest.getCity());
                customer.setRegion(customerRequest.getRegion());
                customer.setIdType(customerRequest.getIdType());
                customer.setEmploymentStatus(customerRequest.getEmploymentStatus());
                customer.setEmployerName(customerRequest.getEmployerName());
                customer.setOccupation(customerRequest.getOccupation());
                customer.setMonthlyIncome(customerRequest.getMonthlyIncome());
                customer.setCreditScore(customerRequest.getCreditScore());
                customer.setAccountNumber(customerRequest.getAccountNumber());
            customer.setStatus(Customer.CustomerStatus.ACTIVE);
            customer.setCreatedBy(currentUser);
            customer.setCreatedAt(LocalDateTime.now());

            Customer savedCustomer = customerRepository.save(customer);

            // Log the action
            auditLogService.logUserAction(currentUser, "CREATE_CUSTOMER", "Customer", savedCustomer.getId());

            return ResponseEntity.ok(savedCustomer);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/customers/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable Long id, 
                                                   @Valid @RequestBody Customer customerRequest,
                                                   Authentication authentication) {
        try {
            Optional<Customer> existingCustomerOpt = customerRepository.findById(id);
            if (existingCustomerOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            Customer existingCustomer = existingCustomerOpt.get();
            
                // Update fields
                existingCustomer.setFirstName(customerRequest.getFirstName());
                existingCustomer.setLastName(customerRequest.getLastName());
                existingCustomer.setEmail(customerRequest.getEmail());
                existingCustomer.setPhone(customerRequest.getPhone());
                existingCustomer.setIdNumber(customerRequest.getIdNumber());
                existingCustomer.setDateOfBirth(customerRequest.getDateOfBirth());
                existingCustomer.setGender(customerRequest.getGender());
                existingCustomer.setMaritalStatus(customerRequest.getMaritalStatus());
                existingCustomer.setAddress(customerRequest.getAddress());
                existingCustomer.setCity(customerRequest.getCity());
                existingCustomer.setRegion(customerRequest.getRegion());
                existingCustomer.setIdType(customerRequest.getIdType());
                existingCustomer.setEmploymentStatus(customerRequest.getEmploymentStatus());
                existingCustomer.setEmployerName(customerRequest.getEmployerName());
                existingCustomer.setOccupation(customerRequest.getOccupation());
                existingCustomer.setMonthlyIncome(customerRequest.getMonthlyIncome());
                existingCustomer.setCreditScore(customerRequest.getCreditScore());
                existingCustomer.setAccountNumber(customerRequest.getAccountNumber());

            Customer updatedCustomer = customerRepository.save(existingCustomer);

            // Log the action
            User currentUser = userRepository.findByUsername(authentication.getName())
                                           .orElseThrow(() -> new RuntimeException("User not found"));
            auditLogService.logUserAction(currentUser, "UPDATE_CUSTOMER", "Customer", updatedCustomer.getId());

            return ResponseEntity.ok(updatedCustomer);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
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
        List<Customer> customers = customerRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrPhoneContaining(
            query, query, query);
        return ResponseEntity.ok(customers);
    }

    // Request DTO
    public static class CustomerRequest {
        private String firstName;
        private String lastName;
        private String email;
        private String phone;
        private String idNumber;
        private java.time.LocalDate dateOfBirth;
        private String gender;
        private String maritalStatus;
        private String address;
        private String city;
        private String region;
        private String idType;
        private String employmentStatus;
        private String employerName;
        private String occupation;
        private java.math.BigDecimal monthlyIncome;
        private Integer creditScore;
        private String accountNumber;

        // Getters and setters
        public String getFirstName() { return firstName; }
        public void setFirstName(String firstName) { this.firstName = firstName; }
        public String getLastName() { return lastName; }
        public void setLastName(String lastName) { this.lastName = lastName; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }
        public String getIdNumber() { return idNumber; }
        public void setIdNumber(String idNumber) { this.idNumber = idNumber; }
        public java.time.LocalDate getDateOfBirth() { return dateOfBirth; }
        public void setDateOfBirth(java.time.LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }
        public String getOccupation() { return occupation; }
        public void setOccupation(String occupation) { this.occupation = occupation; }
        public java.math.BigDecimal getMonthlyIncome() { return monthlyIncome; }
        public void setMonthlyIncome(java.math.BigDecimal monthlyIncome) { this.monthlyIncome = monthlyIncome; }
        public Integer getCreditScore() { return creditScore; }
        public void setCreditScore(Integer creditScore) { this.creditScore = creditScore; }
        public String getGender() { return gender; }
        public void setGender(String gender) { this.gender = gender; }
        public String getMaritalStatus() { return maritalStatus; }
        public void setMaritalStatus(String maritalStatus) { this.maritalStatus = maritalStatus; }
        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }
        public String getRegion() { return region; }
        public void setRegion(String region) { this.region = region; }
        public String getIdType() { return idType; }
        public void setIdType(String idType) { this.idType = idType; }
        public String getEmploymentStatus() { return employmentStatus; }
        public void setEmploymentStatus(String employmentStatus) { this.employmentStatus = employmentStatus; }
        public String getEmployerName() { return employerName; }
        public void setEmployerName(String employerName) { this.employerName = employerName; }
        public String getAccountNumber() { return accountNumber; }
        public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    }
}