package dev.kelvyn.pulsedesk_api.ticket.dto;

import dev.kelvyn.pulsedesk_api.ticket.enums.TicketComplexityLevel;
import dev.kelvyn.pulsedesk_api.ticket.enums.TicketStatus;
import lombok.*;

@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class TicketResponse {
    private Long id;
    private String title;
    private String description;
    private boolean isCritical;
    private TicketStatus ticketStatus;
    private TicketComplexityLevel ticketComplexityLevel;
    private Long customerId;
    private Long technicianId;
}
