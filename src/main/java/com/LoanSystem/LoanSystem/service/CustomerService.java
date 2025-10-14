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
        customer.setFirstName(request.getFirstName());
        customer.setLastName(request.getLastName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());
        customer.setIdNumber(request.getIdNumber());
        customer.setDateOfBirth(request.getDateOfBirth());
        customer.setAddress(request.getAddress());
        customer.setOccupation(request.getOccupation());
        customer.setMonthlyIncome(request.getMonthlyIncome());
        customer.setCreditScore(request.getCreditScore());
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
        String oldValues = "Customer: " + customer.getFullName() + ", Phone: " + customer.getPhone();
        
        customer.setFirstName(request.getFirstName());
        customer.setLastName(request.getLastName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());
        customer.setDateOfBirth(request.getDateOfBirth());
        customer.setAddress(request.getAddress());
        customer.setOccupation(request.getOccupation());
        customer.setMonthlyIncome(request.getMonthlyIncome());
        customer.setCreditScore(request.getCreditScore());
        
        Customer savedCustomer = customerRepository.save(customer);
        
        // Log the action
        String newValues = "Customer: " + savedCustomer.getFullName() + ", Phone: " + savedCustomer.getPhone();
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
