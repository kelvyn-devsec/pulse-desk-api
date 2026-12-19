package dev.kelvyn.pulsedesk_api.ticket.dto;

import dev.kelvyn.pulsedesk_api.ticket.enums.TicketComplexityLevel;
import jakarta.validation.constraints.NotNull;

public record TicketUpdateComplexityRequest(
    @NotNull(message = "O nível de complexidade do ticket é obrigatório")
    TicketComplexityLevel complexityLevel
) {
    
}
