package dev.kelvyn.pulsedesk_api.technician.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TechnicianRole {

    JUNIOR_SUPPORT("1", false),
    MID_SUPPORT("2", false),
    SENIOR_SUPPORT("3", true),
    LEAD_SUPPORT("4", true);
    
    private final String level;
    private final boolean canHandleCritical;
}
