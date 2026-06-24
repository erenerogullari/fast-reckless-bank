package com.example.fast_reckless_bank.customer;

import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("")
    @ResponseStatus(HttpStatus.CREATED)
    public Customer createCustomer(@RequestParam String email) {
        return this.customerService.createCustomer(email);
    }

    @GetMapping("/{id}")
    public Customer getCustomer(@PathVariable UUID id) {
        return this.customerService.getCustomer(id);
    }

    @GetMapping("")
    public List<Customer> getAllCustomers() {
        return this.customerService.getAllCustomers();
    }
}
