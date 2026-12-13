package dev.kelvyn.pulsedesk_api.technician.enums;

import dev.kelvyn.pulsedesk_api.ticket.enums.TicketComplexityLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TechnicianRole {

    JUNIOR_SUPPORT(1),
    MID_SUPPORT(2),
    SENIOR_SUPPORT(3),
    LEAD_SUPPORT(4);
    
    private final Integer level;

    public boolean canHandle(TicketComplexityLevel complexityLevel){
        if(this.level >= complexityLevel.getLevel()){
            return true;
        }
        return false;
    }
}
