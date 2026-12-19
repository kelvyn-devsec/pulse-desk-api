package dev.kelvyn.pulsedesk_api.customer.dto;

import dev.kelvyn.pulsedesk_api.customer.enums.CustomerStatus;
import jakarta.validation.constraints.NotNull;

public record CustomerUpdateStatusRequest(
    @NotNull(message = "O novo status do cliente é obrigatório")
    CustomerStatus status
) {}
