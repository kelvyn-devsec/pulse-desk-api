package dev.kelvyn.pulsedesk_api.ticket.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import dev.kelvyn.pulsedesk_api.core.exception.custom.InvalidStateTransitionException;
import dev.kelvyn.pulsedesk_api.core.exception.custom.NotFoundException;
import dev.kelvyn.pulsedesk_api.customer.enums.CustomerStatus;
import dev.kelvyn.pulsedesk_api.customer.model.CustomerEntity;
import dev.kelvyn.pulsedesk_api.customer.repository.CustomerRepository;
import dev.kelvyn.pulsedesk_api.technician.model.TechnicianEntity;
import dev.kelvyn.pulsedesk_api.technician.repository.TechnicianRepository;
import dev.kelvyn.pulsedesk_api.ticket.dto.TicketRequestCreate;
import dev.kelvyn.pulsedesk_api.ticket.dto.TicketRequestUpdate;
import dev.kelvyn.pulsedesk_api.ticket.dto.TicketResponse;
import dev.kelvyn.pulsedesk_api.ticket.mapper.TicketMapper;
import dev.kelvyn.pulsedesk_api.ticket.model.TicketEntity;
import dev.kelvyn.pulsedesk_api.ticket.repository.TicketRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final CustomerRepository customerRepository;
    private final TechnicianRepository technicianRepository;
    private final TicketRepository ticketRepository;
    private final TicketMapper ticketMapper;

    @Transactional(readOnly = true)
    public TicketResponse findTicket(Long id){
        TicketEntity ticket = ticketRepository.findById(id).orElseThrow( () -> new NotFoundException("Não foi possivel encontrar o ticket"));

        return ticketMapper.toResponse(ticket);
    }

    @Transactional
    public TicketResponse createTicket(TicketRequestCreate request){
        CustomerEntity customer = customerRepository.findById(request.getCustomerId()).orElseThrow( () -> new NotFoundException("Não foi possivel encontrar o cliente!"));

        TicketEntity ticket = ticketMapper.createTicket(request);
        ticket.setCustomer(customer);

        if(customer.getCustomerStatus() != CustomerStatus.ACTIVE){
            throw new InvalidStateTransitionException("Clientes que não estão ativos não podem realizar chamados");
        }

        ticketRepository.save(ticket);

        return ticketMapper.toResponse(ticket);
    }

    @Transactional
    public TicketResponse assignTechnicianTicket(TicketRequestUpdate request, Long id){
        TicketEntity ticket = ticketRepository.findById(id).orElseThrow( () -> new NotFoundException("Não foi possivel encontrar o ticket!"));
        TechnicianEntity technician = technicianRepository.findById(request.getTechnicianId()).orElseThrow( () -> new NotFoundException("Não foi possivel encontrar o técnico"));

        ticket.assignTo(technician);

        ticketRepository.save(ticket);

        return ticketMapper.toResponse(ticket);
    }
 
    @Transactional
    public TicketResponse startTicketResolution(Long id){
        TicketEntity ticket = ticketRepository.findById(id).orElseThrow(() -> new NotFoundException("Não foi possivel encontrar o ticket"));

        ticket.solvingProblem();

        ticketRepository.save(ticket);

        return ticketMapper.toResponse(ticket);
    }

    @Transactional
    public TicketResponse finishTicket(Long id){
        TicketEntity ticket = ticketRepository.findById(id).orElseThrow(() -> new NotFoundException("Não foi possivel encontrar o ticket"));

        ticket.finishCall();

        ticketRepository.save(ticket);

        return ticketMapper.toResponse(ticket);
    }

    @Transactional
    public TicketResponse pauseTicket(Long id){
        TicketEntity ticket = ticketRepository.findById(id).orElseThrow(() -> new NotFoundException("Não foi possivel encontrar o ticket"));

        ticket.pauseCall();

        ticketRepository.save(ticket);

        return ticketMapper.toResponse(ticket);
    }

    @Transactional
    public TicketResponse cancelTicket(Long id){
        TicketEntity ticket = ticketRepository.findById(id).orElseThrow(() -> new NotFoundException("Não foi possivel encontrar o ticket"));

        ticket.cancelCall();
        
        ticketRepository.save(ticket);

        return ticketMapper.toResponse(ticket);
    }

    @Transactional
    public TicketResponse resumeTicket(Long id, TicketRequestUpdate requestUpdate ){
        TicketEntity ticket = ticketRepository.findById(id).orElseThrow(() -> new NotFoundException("Não foi possivel encontrar o ticket"));
        TechnicianEntity technician = technicianRepository.findById(requestUpdate.getTechnicianId()).orElseThrow(() -> new NotFoundException("Não foi possivele encontrar o técncio"));

        ticket.resumeCall(technician);

        ticketRepository.save(ticket);

        return ticketMapper.toResponse(ticket);
    }

    @Transactional
    public TicketResponse changeComlexityTicket(Long id, TicketRequestUpdate requestUpdate){
        TicketEntity ticket = ticketRepository.findById(id).orElseThrow(() -> new NotFoundException("Não foi possivel encontrar o ticket"));

        ticket.changeComplexityLevel(requestUpdate.getTicketComplexityLevel());

        ticketRepository.save(ticket);

        return ticketMapper.toResponse(ticket);
    }
}
