package dev.kelvyn.pulsedesk_api.ticket.model;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;

import dev.kelvyn.pulsedesk_api.core.exception.custom.InvalidStateTransitionException;
import dev.kelvyn.pulsedesk_api.customer.model.CustomerEntity;
import dev.kelvyn.pulsedesk_api.technician.model.TechnicianEntity;
import dev.kelvyn.pulsedesk_api.ticket.enums.TicketComplexityLevel;
import dev.kelvyn.pulsedesk_api.ticket.enums.TicketStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "ticket")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class TicketEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @EqualsAndHashCode.Include
    private Long id;

    @Setter
    @Column(nullable = false, length = 100)
    private String title;

    @Setter
    @Column(nullable = false, length = 2000)
    private String description;

    @Setter
    @Column(nullable = false)
    private Boolean isCritical;

    @Column(name = "ticket_status", nullable = false)
    @Enumerated(value = EnumType.STRING)
    private TicketStatus ticketStatus;

    @Column(name = "ticket_complexity_level", nullable = false)
    @Enumerated(value = EnumType.STRING)
    private TicketComplexityLevel ticketComplexityLevel;

    @Column(name = "created_at", nullable = false, updatable = false)
    @CreationTimestamp
    private Instant createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private CustomerEntity customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "technician_id")
    private TechnicianEntity technician;

    @Builder
    public TicketEntity(String title, String description, TicketComplexityLevel ticketComplexityLevel, CustomerEntity customer, Boolean isCritical){
        this.title = title;
        this.description = description;
        this.ticketStatus = TicketStatus.CREATED;
        this.ticketComplexityLevel = ticketComplexityLevel;
        this.customer = customer;
        this.isCritical = isCritical;
    }

    public void assignTo(TechnicianEntity technicianEntity){
        boolean canAssign = this.ticketStatus == TicketStatus.CREATED
            || (this.ticketStatus == TicketStatus.PAUSED && this.technician == null);

        if(!canAssign){
            throw new InvalidStateTransitionException("Só é possível atribuir um técnico a chamados recém-criados ou pausados sem técnico");
        }

        validateActiveCustomer();
        validateTechnician(technicianEntity);

        this.technician = technicianEntity;
        this.ticketStatus = TicketStatus.IN_PROGRESS;
    }

    public void solvingProblem(){
        if(this.ticketStatus == TicketStatus.IN_RESOLUTION){
            throw new InvalidStateTransitionException("O chamado já está em resolução");
        }

        if(this.ticketStatus != TicketStatus.IN_PROGRESS){
            throw new InvalidStateTransitionException("O chamado precisa estar em andamento para iniciar a resolução");
        }

        this.ticketStatus = TicketStatus.IN_RESOLUTION;
    }

    public void finishCall(){
        if(this.ticketStatus == TicketStatus.FINISHED){
            throw new InvalidStateTransitionException("O chamado já foi finalizado");
        }

        if(this.ticketStatus != TicketStatus.IN_RESOLUTION){
            throw new InvalidStateTransitionException("O chamado precisa estar em resolução para ser finalizado");
        }

        this.ticketStatus = TicketStatus.FINISHED;
    }

    public void pauseCall(){
        if(this.ticketStatus == TicketStatus.PAUSED){
            throw new InvalidStateTransitionException("O chamado já está pausado");
        }

        if(this.ticketStatus != TicketStatus.IN_PROGRESS && this.ticketStatus != TicketStatus.IN_RESOLUTION){
            throw new InvalidStateTransitionException("Só é possível pausar chamados em andamento ou em resolução");
        }

        this.ticketStatus = TicketStatus.PAUSED;
    }

    public void resumeCall(){
        if(this.ticketStatus == TicketStatus.IN_PROGRESS){
            throw new InvalidStateTransitionException("O chamado já está em andamento");
        }

        if(this.ticketStatus != TicketStatus.PAUSED){
            throw new InvalidStateTransitionException("O chamado precisa estar pausado para continuar com essa ação");
        }

        if(this.technician == null){
            throw new InvalidStateTransitionException("É necessário atribuir um técnico antes de retomar esse chamado");
        }

        validateActiveCustomer();
        validateTechnician(this.technician);

        this.ticketStatus = TicketStatus.IN_PROGRESS;
    }

    public void cancelCall(){
        if(this.ticketStatus == TicketStatus.CANCELED){
            throw new InvalidStateTransitionException("O chamado já está cancelado");
        }

        if(this.ticketStatus == TicketStatus.FINISHED){
            throw new InvalidStateTransitionException("O chamado não pode ser cancelado porque já foi finalizado");
        }

        this.ticketStatus = TicketStatus.CANCELED;
    }

    public void changeComplexityLevel(TicketComplexityLevel complexityLevel){
        if(isClosed()){
            throw new InvalidStateTransitionException("Não é possível mudar o nível de complexidade de chamados finalizados ou cancelados");
        }

        if(complexityLevel == null){
            throw new IllegalArgumentException("O nível de complexidade não pode ser nulo");
        }

        this.ticketComplexityLevel = complexityLevel;

        if(this.technician != null && !this.technician.canHandle(complexityLevel)){
            if(this.ticketStatus != TicketStatus.PAUSED){
                pauseCall();
            }
            this.technician = null;
        }
    }

    public boolean isClosed(){
        return this.ticketStatus == TicketStatus.FINISHED || this.ticketStatus == TicketStatus.CANCELED;
    }

    private void validateActiveCustomer(){
        if(this.customer == null || !this.customer.isActive()){
            throw new InvalidStateTransitionException("O cliente não está ativo para essa operação");
        }
    }

    private void validateTechnician(TechnicianEntity technicianEntity){
        if(technicianEntity == null){
            throw new IllegalArgumentException("O técnico não pode ser nulo");
        }

        if(!technicianEntity.isActive()){
            throw new InvalidStateTransitionException("O técnico não está ativo no momento");
        }

        if(!technicianEntity.canHandle(this.ticketComplexityLevel)){
            throw new InvalidStateTransitionException("Esse técnico não tem nível para lidar com a complexidade desse chamado");
        }
    }
}
