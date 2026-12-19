package dev.kelvyn.pulsedesk_api.customer.dto;

import java.time.Instant;

import dev.kelvyn.pulsedesk_api.customer.enums.CustomerStatus;
import dev.kelvyn.pulsedesk_api.customer.model.CustomerEntity;

public record CustomerResponse(
    Long id,
    String name,
    Integer age,
    String local,
    String cpf,
    String email,
    CustomerStatus customerStatus,
    Instant createdAt
) {
    public static CustomerResponse from(CustomerEntity customer) {
        return new CustomerResponse(
            customer.getId(),
            customer.getName(),
            customer.getAge(),
            customer.getLocal(),
            customer.getCpf(),
            customer.getEmail(),
            customer.getCustomerStatus(),
            customer.getCreatedAt()
        );
    }
}
