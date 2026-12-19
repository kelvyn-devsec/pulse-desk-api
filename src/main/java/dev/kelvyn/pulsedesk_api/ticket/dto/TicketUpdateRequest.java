package dev.kelvyn.pulsedesk_api.ticket.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TicketUpdateRequest(
    
    @Size(max = 100, message = "O título do ticket não pode ter mais de 100 caracteres")
    String title,

    @Size(min = 100, max = 2000, message = "A descrição do ticket tem que ter entre 100 e 2000 caracteres")
    String description,

    @NotNull(message = "O status do ticket não pode ser nulo")
    Boolean isCritical
) {

}
