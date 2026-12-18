package dev.kelvyn.pulsedesk_api.ticket.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.kelvyn.pulsedesk_api.ticket.dto.TicketRequestCreate;
import dev.kelvyn.pulsedesk_api.ticket.dto.TicketRequestUpdate;
import dev.kelvyn.pulsedesk_api.ticket.dto.TicketResponse;
import dev.kelvyn.pulsedesk_api.ticket.service.TicketService;
import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController
@RequestMapping("/ticket")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;
    
    @GetMapping("{id}")
    public TicketResponse findTicket(@PathVariable Long id) {
        return ticketService.findTicket(id);
    }

    @PostMapping
    public TicketResponse postTicketCall(@Valid @RequestBody TicketRequestCreate request) {
        
        return ticketService.createTicket(request);
    }
    
    @PatchMapping("/{id}/assign")
    public TicketResponse assignTechnicianTicket(@RequestBody TicketRequestUpdate entity, @PathVariable Long id) {
        return ticketService.assignTechnicianTicket(entity, id);
    }

    @PatchMapping("/{id}/complexity")
    public TicketResponse changeTicketCompleixty(@PathVariable Long id, @RequestBody TicketRequestUpdate request) {
        return ticketService.changeComlexityTicket(id, request);
    }
    
    @PatchMapping("/{id}/start-resolution")
    public TicketResponse startResolution(@PathVariable Long id) {
        return ticketService.startTicketResolution(id);
    }

    @PatchMapping("/{id}/finish")
    public TicketResponse finishTicket(@PathVariable Long id) {
        return ticketService.finishTicket(id);
    }

    @PatchMapping("/{id}/pause")
    public TicketResponse pauseTicket(@PathVariable Long id) {
        return ticketService.pauseTicket(id);
    }

    @PatchMapping("/{id}/resume")
    public TicketResponse resumeTicket(@PathVariable Long id, @RequestBody TicketRequestUpdate request) {
        return ticketService.resumeTicket(id, request);
    }
    
    @PatchMapping("/{id}/cancel")
    public TicketResponse cancelTicket(@PathVariable Long id) {
        return ticketService.cancelTicket(id);
    }
}
