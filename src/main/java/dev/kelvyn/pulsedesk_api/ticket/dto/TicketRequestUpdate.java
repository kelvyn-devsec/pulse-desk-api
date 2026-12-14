package dev.kelvyn.pulsedesk_api.ticket.dto;

import dev.kelvyn.pulsedesk_api.ticket.enums.TicketComplexityLevel;
import dev.kelvyn.pulsedesk_api.ticket.enums.TicketStatus;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class TicketRequestUpdate {

    @Size(min = 10, max = 100, message = "Precisamos que o título tenha entre 10 e 100 caracteres")
    @Pattern(regexp = "^.*\\S.*$", message = "Precisa de um titulo que tenha pelo menos 1 letra.")
    private String title;
    
    @Size(min = 50, max = 2000, message = "Precisamos que a descrição tenha entre 50 e 255 caracteres")
    private String description;

    private Boolean isCritical;

    private TicketStatus ticketStatus;

    private TicketComplexityLevel ticketComplexityLevel;

    private Long technicianId;
}