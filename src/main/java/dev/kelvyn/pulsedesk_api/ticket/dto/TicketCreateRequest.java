package dev.kelvyn.pulsedesk_api.ticket.dto;

import dev.kelvyn.pulsedesk_api.ticket.enums.TicketComplexityLevel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TicketCreateRequest(
    @NotBlank(message = "O título do ticket é obrigatório")
    String title,

    @NotBlank(message = "A descrição do ticket é obrigatória")
    @Size(min = 100, max = 2000, message = "A descrição do ticket tem que ter entre 100 e 2000 caracteres")
    String description,

    @NotNull(message = "É obrigatório informar se o ticket é crítico ou não")
    Boolean isCritical,

    @NotNull(message = "O nível de complexidade do ticket é obrigatório")
    TicketComplexityLevel complexityLevel,
    
    @NotNull(message = "O ID do cliente é obrigatório")
    Long customerId
) {

}
