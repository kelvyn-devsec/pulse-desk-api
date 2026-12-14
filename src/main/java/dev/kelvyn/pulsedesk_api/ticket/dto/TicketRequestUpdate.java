package dev.kelvyn.pulsedesk_api.ticket.dto;

import dev.kelvyn.pulsedesk_api.ticket.enums.TicketComplexityLevel;
import dev.kelvyn.pulsedesk_api.ticket.enums.TicketStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class TicketRequestUpdate {

    @NotBlank(message = "Precisa de um titulo.")
    @Size(min = 10, max = 100, message = "Precisamos que o título tenha entre 10 e 100 caracteres")
    private String title;
    
    @Size(min = 50, max = 2000, message = "Precisamos que a descrição tenha entre 50 e 255 caracteres")
    @NotBlank(message = "Precisa de uma descrição.")
    private String description;

    private Boolean isCritical;

    private TicketStatus ticketStatus;

    private TicketComplexityLevel ticketComplexityLevel;

    private Long technicianId;
}