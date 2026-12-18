package dev.kelvyn.pulsedesk_api.ticket.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.MappingConstants.ComponentModel;

import dev.kelvyn.pulsedesk_api.ticket.dto.TicketRequestCreate;
import dev.kelvyn.pulsedesk_api.ticket.dto.TicketRequestUpdate;
import dev.kelvyn.pulsedesk_api.ticket.dto.TicketResponse;
import dev.kelvyn.pulsedesk_api.ticket.model.TicketEntity;

@Mapper(componentModel = ComponentModel.SPRING)
public interface TicketMapper {
    
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "customer", ignore = true)
    TicketEntity createTicket(TicketRequestCreate request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "technician", ignore = true)
    @Mapping(target = "customer", ignore = true)
    void updateTicket(TicketRequestUpdate request, @MappingTarget TicketEntity ticket);

    @Mapping(target = "technicianId", source = "technician.id")
    @Mapping(target = "customerId", source = "customer.id")
    TicketResponse toResponse(TicketEntity ticketEntity);
}
