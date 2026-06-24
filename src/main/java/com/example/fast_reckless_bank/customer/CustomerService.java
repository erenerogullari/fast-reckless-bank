package com.example.fast_reckless_bank.customer;

import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public synchronized Customer createCustomer(String email) {
        String normalizedEmail = this.normalizeEmail(email);

        if (this.customerRepository.findByEmail(normalizedEmail).isPresent()) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "A customer already exists with email: " + normalizedEmail
            );
        }

        Customer customer = new Customer(normalizedEmail);

        return this.customerRepository.save(customer);
    }

    public Customer getCustomer(UUID id) {
        return this.customerRepository
            .findById(id)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Customer not found: " + id
                )
            );
    }

    public List<Customer> getAllCustomers() {
        return this.customerRepository.findAll();
    }

    private String normalizeEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Email must not be empty"
            );
        }

        return email.trim().toLowerCase();
    }
}
