package dev.kelvyn.pulsedesk_api.ticket.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.kelvyn.pulsedesk_api.ticket.model.TicketEntity;

public interface TicketRepository extends JpaRepository<TicketEntity, Long>{
    
}
