package dev.kelvyn.pulsedesk_api.ticket.dto;

public record TicketUpdateRequest(
    String title,
    String description,
    Boolean isCritical
) {

}
