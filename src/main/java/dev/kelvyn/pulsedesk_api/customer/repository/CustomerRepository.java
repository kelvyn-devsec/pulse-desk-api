package dev.kelvyn.pulsedesk_api.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.kelvyn.pulsedesk_api.customer.model.CustomerEntity;

public interface CustomerRepository extends JpaRepository<CustomerEntity, Long>{
    
}
