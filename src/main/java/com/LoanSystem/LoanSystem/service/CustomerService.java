package com.LoanSystem.LoanSystem.service;

import com.LoanSystem.LoanSystem.dto.CustomerRequest;
import com.LoanSystem.LoanSystem.entity.Customer;
import com.LoanSystem.LoanSystem.entity.User;
import com.LoanSystem.LoanSystem.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CustomerService {
    
    @Autowired
    private CustomerRepository customerRepository;
    
    @Autowired
    private AuthService authService;
    
    @Autowired
    private AuditLogService auditLogService;
    
    public Customer createCustomer(CustomerRequest request) {
        User currentUser = authService.getCurrentUser();
        
        // Generate unique customer ID
        String customerId = generateCustomerId();
        
        Customer customer = new Customer();
        customer.setCustomerId(customerId);
        customer.setName(request.getName());
        // Split name into first/last for legacy DB columns
        if (request.getName() != null) {
            String[] parts = request.getName().trim().split("\\s+", 2);
            customer.setFirstName(parts[0]);
            if (parts.length > 1) customer.setLastName(parts[1]);
        }
        customer.setMaritalStatus(request.getMaritalStatus());
        customer.setEmploymentStatus(request.getEmploymentStatus());
        customer.setEmployerName(request.getEmployerName());
        customer.setDateOfBirth(request.getDateOfBirth());
        customer.setIdType(request.getIdType());
        customer.setIdCard(request.getIdCard());
        customer.setAddress(request.getAddress());
        customer.setPhoneNumber(request.getPhoneNumber());
        // Optional fields if present in DTO (no-op if null)
        // email/occupation/income/creditScore do not exist on current Customer entity
        customer.setCreatedBy(currentUser);
        
        Customer savedCustomer = customerRepository.save(customer);
        
        // Log the action
        auditLogService.logUserAction(currentUser, "CREATE_CUSTOMER", "CUSTOMER", savedCustomer.getId(), 
                null, "Customer created: " + customer.getFullName(), null, null);
        
        return savedCustomer;
    }
    
    public List<Customer> getAllCustomers() {
        User currentUser = authService.getCurrentUser();
        
        // Role-based access control
        if (currentUser.getRole() == User.UserRole.SYSTEM_ADMIN || 
            currentUser.getRole() == User.UserRole.CREDIT_MANAGER ||
            currentUser.getRole() == User.UserRole.COMPLIANCE_OFFICER) {
            return customerRepository.findAll();
        } else {
            // Branch managers and others can only see customers from their branch
            return customerRepository.findByBranch(currentUser.getBranch());
        }
    }
    
    public Optional<Customer> getCustomerById(Long id) {
        return customerRepository.findById(id);
    }
    
    public Optional<Customer> getCustomerByCustomerId(String customerId) {
        return customerRepository.findByCustomerId(customerId);
    }
    
    public List<Customer> searchCustomers(String searchTerm) {
        return customerRepository.findBySearchTerm(searchTerm);
    }
    
    public Customer updateCustomer(Long id, CustomerRequest request) {
        User currentUser = authService.getCurrentUser();
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        
        // Store old values for audit
        String oldValues = "Customer: " + customer.getFullName() + ", Phone: " + customer.getPhoneNumber();
        
        customer.setName(request.getName());
        if (request.getName() != null) {
            String[] parts = request.getName().trim().split("\\s+", 2);
            customer.setFirstName(parts[0]);
            if (parts.length > 1) customer.setLastName(parts[1]);
            else customer.setLastName(null);
        }
        customer.setMaritalStatus(request.getMaritalStatus());
        customer.setEmploymentStatus(request.getEmploymentStatus());
        customer.setEmployerName(request.getEmployerName());
        customer.setDateOfBirth(request.getDateOfBirth());
        customer.setIdType(request.getIdType());
        customer.setIdCard(request.getIdCard());
        customer.setAddress(request.getAddress());
        customer.setPhoneNumber(request.getPhoneNumber());
        
        Customer savedCustomer = customerRepository.save(customer);
        
        // Log the action
        String newValues = "Customer: " + savedCustomer.getFullName() + ", Phone: " + savedCustomer.getPhoneNumber();
        auditLogService.logUserAction(currentUser, "UPDATE_CUSTOMER", "CUSTOMER", savedCustomer.getId(), 
                oldValues, newValues, null, null);
        
        return savedCustomer;
    }
    
    public void deleteCustomer(Long id) {
        User currentUser = authService.getCurrentUser();
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        
        customerRepository.delete(customer);
        
        // Log the action
        auditLogService.logUserAction(currentUser, "DELETE_CUSTOMER", "CUSTOMER", id, 
                "Customer: " + customer.getFullName(), null, null, null);
    }
    
    private String generateCustomerId() {
        // Generate customer ID in format CUST001, CUST002, etc.
        Long count = customerRepository.count();
        return String.format("CUST%03d", count + 1);
    }
}
