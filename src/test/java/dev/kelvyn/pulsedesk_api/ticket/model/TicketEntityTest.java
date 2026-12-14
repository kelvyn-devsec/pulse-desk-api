package dev.kelvyn.pulsedesk_api.ticket.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import dev.kelvyn.pulsedesk_api.core.exception.custom.InvalidStateTransitionException;
import dev.kelvyn.pulsedesk_api.technician.enums.TechnicianRole;
import dev.kelvyn.pulsedesk_api.technician.model.TechnicianEntity;
import dev.kelvyn.pulsedesk_api.ticket.enums.TicketComplexityLevel;
import dev.kelvyn.pulsedesk_api.ticket.enums.TicketStatus;

class TicketEntityTest {

    @Test
    void rejectsRepeatedStateTransitions() {
        TicketEntity ticket = newTicket();
        TechnicianEntity technician = TechnicianEntity.builder()
            .technicianRole(TechnicianRole.JUNIOR_SUPPORT)
            .build();

        ticket.assignTo(technician);
        assertThrows(InvalidStateTransitionException.class, () -> ticket.assignTo(technician));
        assertEquals(TicketStatus.IN_PROGRESS, ticket.getTicketStatus());

        ticket.solvingProblem();
        assertThrows(InvalidStateTransitionException.class, ticket::solvingProblem);
        assertEquals(TicketStatus.IN_RESOLUTION, ticket.getTicketStatus());

        ticket.pauseCall();
        assertThrows(InvalidStateTransitionException.class, ticket::pauseCall);
        assertEquals(TicketStatus.PAUSED, ticket.getTicketStatus());

        ticket.resumeCall();
        assertThrows(InvalidStateTransitionException.class, ticket::resumeCall);
        assertEquals(TicketStatus.IN_PROGRESS, ticket.getTicketStatus());

        ticket.solvingProblem();
        ticket.finishCall();
        assertThrows(InvalidStateTransitionException.class, ticket::finishCall);
        assertEquals(TicketStatus.FINISHED, ticket.getTicketStatus());
        assertThrows(InvalidStateTransitionException.class, ticket::cancelCall);
        assertEquals(TicketStatus.FINISHED, ticket.getTicketStatus());
    }

    @Test
    void rejectsCancelingAnAlreadyCanceledTicket() {
        TicketEntity ticket = newTicket();

        ticket.cancelCall();
        assertThrows(InvalidStateTransitionException.class, ticket::cancelCall);

        assertEquals(TicketStatus.CANCELED, ticket.getTicketStatus());
    }

    @Test
    void changesComplexityWhenNoTechnicianIsAssigned() {
        TicketEntity ticket = newTicket();

        ticket.changeComplexityLevel(TicketComplexityLevel.MID);

        assertEquals(TicketComplexityLevel.MID, ticket.getTicketComplexityLevel());
        assertEquals(TicketStatus.CREATED, ticket.getTicketStatus());
    }

    private TicketEntity newTicket() {
        return TicketEntity.builder()
            .title("Example ticket")
            .description("A sufficiently detailed ticket description.")
            .ticketComplexityLevel(TicketComplexityLevel.LOW)
            .isCritical(false)
            .build();
    }
}
