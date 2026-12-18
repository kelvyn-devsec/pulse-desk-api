package dev.kelvyn.pulsedesk_api.ticket.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import dev.kelvyn.pulsedesk_api.core.exception.custom.InvalidStateTransitionException;
import dev.kelvyn.pulsedesk_api.customer.enums.CustomerStatus;
import dev.kelvyn.pulsedesk_api.customer.model.CustomerEntity;
import dev.kelvyn.pulsedesk_api.technician.enums.TechnicianRole;
import dev.kelvyn.pulsedesk_api.technician.model.TechnicianEntity;
import dev.kelvyn.pulsedesk_api.ticket.enums.TicketComplexityLevel;
import dev.kelvyn.pulsedesk_api.ticket.enums.TicketStatus;

class TicketEntityTest {

    @Test
    void rejectsRepeatedStateTransitions() {
        TicketEntity ticket = newTicket();
        TechnicianEntity technician = newTechnician(TechnicianRole.JUNIOR_SUPPORT);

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

    @Test
    void keepsTechnicianWhenStillQualifiedForNewComplexity() {
        TicketEntity ticket = newTicket();
        TechnicianEntity midTech = newTechnician(TechnicianRole.MID_SUPPORT);

        ticket.assignTo(midTech);
        ticket.changeComplexityLevel(TicketComplexityLevel.MID);

        assertEquals(TicketComplexityLevel.MID, ticket.getTicketComplexityLevel());
        assertEquals(TicketStatus.IN_PROGRESS, ticket.getTicketStatus());
        assertEquals(midTech, ticket.getTechnician());
    }

    @Test
    void pausesAndUnassignsWhenComplexityExceedsTechnicianRoleAndAllowsReassignment() {
        TicketEntity ticket = newTicket();
        TechnicianEntity junior = newTechnician(TechnicianRole.JUNIOR_SUPPORT);
        TechnicianEntity senior = newTechnician(TechnicianRole.SENIOR_SUPPORT);

        ticket.assignTo(junior);
        ticket.changeComplexityLevel(TicketComplexityLevel.HIGH);

        assertEquals(TicketComplexityLevel.HIGH, ticket.getTicketComplexityLevel());
        assertEquals(TicketStatus.PAUSED, ticket.getTicketStatus());
        assertNull(ticket.getTechnician());
        assertThrows(InvalidStateTransitionException.class, ticket::resumeCall);

        ticket.assignTo(senior);
        assertEquals(TicketStatus.IN_PROGRESS, ticket.getTicketStatus());
        assertEquals(senior, ticket.getTechnician());
    }

    @Test
    void rejectsAssigningInactiveTechnicianOrInactiveCustomer() {
        TicketEntity ticket = newTicket();
        TechnicianEntity inactiveTech = newTechnician(TechnicianRole.SENIOR_SUPPORT);
        inactiveTech.deactivate();

        assertThrows(InvalidStateTransitionException.class, () -> ticket.assignTo(inactiveTech));

        ticket.getCustomer().updateCustomerStatus(CustomerStatus.SUSPENDED);
        TechnicianEntity activeTech = newTechnician(TechnicianRole.SENIOR_SUPPORT);
        assertThrows(InvalidStateTransitionException.class, () -> ticket.assignTo(activeTech));
    }

    private TicketEntity newTicket() {
        CustomerEntity customer = CustomerEntity.builder()
            .cpf("123.456.789-09")
            .build();

        return TicketEntity.builder()
            .title("Example ticket")
            .description("A sufficiently detailed ticket description.")
            .ticketComplexityLevel(TicketComplexityLevel.LOW)
            .customer(customer)
            .isCritical(false)
            .build();
    }

    private TechnicianEntity newTechnician(TechnicianRole role) {
        return TechnicianEntity.builder()
            .technicianRole(role)
            .build();
    }
}
