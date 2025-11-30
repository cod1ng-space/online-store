package com.store.service;

import com.store.dto.CustomerDto;
import com.store.exception.DuplicateResourceException;
import com.store.exception.ResourceNotFoundException;
import com.store.mapper.CustomerMapper;
import com.store.model.Customer;
import com.store.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    public List<CustomerDto> getAllCustomers() {
        log.debug("Fetching all customers");
        List<Customer> customers = customerRepository.findAll();
        return customerMapper.toDtoList(customers);
    }

    public CustomerDto getCustomerById(Long id) {
        log.debug("Fetching customer with id: {}", id);
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "id", id));
        return customerMapper.toDto(customer);
    }

    public CustomerDto getCustomerByEmail(String email) {
        log.debug("Fetching customer with email: {}", email);
        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "email", email));
        return customerMapper.toDto(customer);
    }

    @Transactional
    public CustomerDto createCustomer(CustomerDto customerDto) {
        log.debug("Creating new customer with email: {}", customerDto.getEmail());
        
        if (customerRepository.existsByEmail(customerDto.getEmail())) {
            throw new DuplicateResourceException("Customer", "email", customerDto.getEmail());
        }
        
        Customer customer = customerMapper.toEntity(customerDto);
        Customer savedCustomer = customerRepository.save(customer);
        log.info("Customer created successfully with id: {}", savedCustomer.getId());
        return customerMapper.toDto(savedCustomer);
    }

    @Transactional
    public CustomerDto updateCustomer(Long id, CustomerDto customerDto) {
        log.debug("Updating customer with id: {}", id);
        Customer existingCustomer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "id", id));
        
        // Check if email is being changed and if new email already exists
        if (!existingCustomer.getEmail().equals(customerDto.getEmail()) 
            && customerRepository.existsByEmail(customerDto.getEmail())) {
            throw new DuplicateResourceException("Customer", "email", customerDto.getEmail());
        }
        
        customerMapper.updateEntityFromDto(customerDto, existingCustomer);
        Customer updatedCustomer = customerRepository.save(existingCustomer);
        log.info("Customer updated successfully with id: {}", id);
        return customerMapper.toDto(updatedCustomer);
    }

    @Transactional
    public void deleteCustomer(Long id) {
        log.debug("Deleting customer with id: {}", id);
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "id", id));
        customerRepository.delete(customer);
        log.info("Customer deleted successfully with id: {}", id);
    }
}
