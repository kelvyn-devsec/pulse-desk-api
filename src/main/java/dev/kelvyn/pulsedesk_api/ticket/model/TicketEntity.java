package dev.kelvyn.pulsedesk_api.ticket.model;

import java.time.LocalDateTime;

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
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "ticket")
@Setter
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class TicketEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Setter(value = AccessLevel.NONE)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(nullable = false, length = 2000)
    private String description;

    @Column(nullable = false)
    private boolean isCritical;

    @Column(name = "ticket_status", nullable = false)
    @Enumerated(value = EnumType.STRING)
    @Setter(value = AccessLevel.NONE)
    private TicketStatus ticketStatus;

    @Column(name = "ticket_complexity_level", nullable = false)
    @Enumerated(value = EnumType.STRING)
    private TicketComplexityLevel ticketComplexityLevel;

    @Column(name = "created_at", nullable = false, updatable = false)
    @Setter(value = AccessLevel.NONE)
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    @Setter(value = AccessLevel.NONE)
    private CustomerEntity customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "technician_id")
    @Setter(value = AccessLevel.NONE)
    private TechnicianEntity technician;

    public void assignTo(TechnicianEntity technicianEntity){
        if(technicianEntity == null){
            throw new IllegalArgumentException("O argumento não pode ser nulo");
        }

        if(!technicianEntity.getTechnicianRole().canHandle(ticketComplexityLevel)){
            throw new InvalidStateTransitionException("Esse técnico não pode lidar com a complexidade desse chamado devido a complexidade");
        }

        if(this.ticketStatus != TicketStatus.CREATED){
            throw new InvalidStateTransitionException("Só é possível atribuir um técnico a chamados recém-criados");
        }

        this.technician = technicianEntity;
        this.ticketStatus = TicketStatus.IN_PROGRESS;
    }

    public void solvingProblem(){
        if(this.ticketStatus != TicketStatus.IN_PROGRESS){
            throw new InvalidStateTransitionException("O chamado precisa estar em andamento para iniciar a resolução");
        }

        this.ticketStatus = TicketStatus.IN_RESOLUTION;
    }

    public void finishCall(){
        if(this.ticketStatus != TicketStatus.IN_RESOLUTION){
            throw new InvalidStateTransitionException("O chamado precisa estar em resolução para ser finalizado");
        }
        
        this.ticketStatus = TicketStatus.FINISHED;
    }

    public void pauseCall(){
        if(this.ticketStatus == TicketStatus.FINISHED || this.ticketStatus == TicketStatus.CREATED || this.ticketStatus == TicketStatus.CANCELED){
            throw new InvalidStateTransitionException("O chamado não pode ser pausado pois já foi finalizado, cancelado ou acabou de ser criado.");
        }

        if(this.ticketStatus == TicketStatus.PAUSED){
            throw new InvalidStateTransitionException("O chamado já está pausado");
        }

        this.ticketStatus = TicketStatus.PAUSED;
    }

    public void resumeCall(){
        if (this.ticketStatus != TicketStatus.PAUSED) {
            throw new InvalidStateTransitionException("O chamado precisa estar pausado para continuar com essa ação!");
        }

        this.ticketStatus = TicketStatus.IN_PROGRESS;
    }

    public void cancelCall(){
        if(this.ticketStatus == TicketStatus.FINISHED || this.ticketStatus == TicketStatus.CANCELED){
            throw new InvalidStateTransitionException("O chamado não pode ser cancelado pois já foi finalizado ou cancelado.");
        }

        this.ticketStatus = TicketStatus.CANCELED;
    }

    public void changeComplexityLevel(TicketComplexityLevel complexityLevel){
        if(this.ticketStatus.equals(TicketStatus.CANCELED) || this.ticketStatus.equals(TicketStatus.FINISHED)){
            throw new InvalidStateTransitionException("Não é possivel mudar o nível de complexidade de registros que já forma finalizados ou cancelados");
        }

        if(this.technician == null){
            this.ticketComplexityLevel = complexityLevel;
        }

        if(this.technician.getTechnicianRole().getLevel() <= complexityLevel.getLevel()){
            this.technician = null;
            this.ticketComplexityLevel = complexityLevel;
            pauseCall();
        }
        else{
            this.ticketComplexityLevel = complexityLevel;
        }
    }

    @Builder
    public TicketEntity(String title, String description, TicketComplexityLevel ticketComplexityLevel, CustomerEntity customer, boolean isCritical){
        this.title = title;
        this.description = description;
        this.ticketStatus = TicketStatus.CREATED;
        this.ticketComplexityLevel = ticketComplexityLevel;
        this.customer = customer;
        this.isCritical = isCritical;
    }

    @PrePersist
    private void prePersist(){
        if(this.createdAt == null){
            this.createdAt = LocalDateTime.now();
        }
    }
}
