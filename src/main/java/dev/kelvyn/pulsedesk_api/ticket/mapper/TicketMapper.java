package dev.kelvyn.pulsedesk_api.ticket.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.MappingConstants.ComponentModel;

import dev.kelvyn.pulsedesk_api.ticket.dto.TicketRequestCreate;
import dev.kelvyn.pulsedesk_api.ticket.dto.TicketRequestUpdate;
import dev.kelvyn.pulsedesk_api.ticket.model.TicketEntity;

@Mapper(componentModel = ComponentModel.SPRING)
public interface TicketMapper {
    
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void createTicket(TicketRequestCreate request, @MappingTarget TicketEntity ticket);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateTicket(TicketRequestUpdate request, @MappingTarget TicketEntity ticket);
}
