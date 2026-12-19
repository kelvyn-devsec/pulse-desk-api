package dev.kelvyn.pulsedesk_api.technician.dto;

import dev.kelvyn.pulsedesk_api.technician.enums.TechnicianRole;
import jakarta.validation.constraints.NotNull;

public record TechnicianUpdateRoleRequest(
    @NotNull(message = "O cargo do técnico é obrigatório")
    TechnicianRole technicianRole
) {
    
}
