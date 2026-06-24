package com.example.fast_reckless_bank.customer;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Repository;

@Repository
public class CustomerRepository {

    private final ConcurrentHashMap<UUID, Customer> customers =
        new ConcurrentHashMap<>();

    public Customer save(Customer customer) {
        this.customers.put(customer.getId(), customer);
        return customer;
    }

    public Optional<Customer> findById(UUID id) {
        return Optional.ofNullable(this.customers.get(id));
    }

    public Optional<Customer> findByEmail(String email) {
        return this.customers
            .values()
            .stream()
            .filter(customer -> customer.getEmail().equalsIgnoreCase(email))
            .findFirst();
    }

    public List<Customer> findAll() {
        return List.copyOf(this.customers.values());
    }
}
