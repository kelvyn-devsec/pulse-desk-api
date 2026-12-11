package dev.kelvyn.pulsedesk_api.ticket.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum TicketComplexityLevel {
    LOW(1),
    MID(2),
    HIGH(3),
    SEVERE(4);

    private final Integer level;

}