package dev.kelvyn.pulsedesk_api.ticket.dto;

import jakarta.validation.constraints.NotNull;

public record TicketAssignRequest(
    @NotNull(message = "O ID do técnico é obrigatório")
    Long technicianId
) {

}
