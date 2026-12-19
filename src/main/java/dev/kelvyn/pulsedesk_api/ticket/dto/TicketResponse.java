package dev.kelvyn.pulsedesk_api.ticket.dto;

import java.time.Instant;

import dev.kelvyn.pulsedesk_api.ticket.enums.TicketComplexityLevel;
import dev.kelvyn.pulsedesk_api.ticket.enums.TicketStatus;
import dev.kelvyn.pulsedesk_api.ticket.model.TicketEntity;
public record TicketResponse(
    Long id,
    String title,
    String description,
    Boolean isCritical,
    TicketStatus ticketStatus,
    TicketComplexityLevel complexityLevel,
    Instant createdAt,
    Long customerId,
    Long technicianId
) {

    public static TicketResponse from(TicketEntity ticket) {
        return new TicketResponse(
            ticket.getId(),
            ticket.getTitle(),
            ticket.getDescription(),
            ticket.getIsCritical(),
            ticket.getTicketStatus(),
            ticket.getTicketComplexityLevel(),
            ticket.getCreatedAt(),
            ticket.getCustomer().getId(),
            ticket.getTechnician() != null ? ticket.getTechnician().getId() : null
        );
    }

}