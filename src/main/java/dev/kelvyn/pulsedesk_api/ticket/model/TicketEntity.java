package dev.kelvyn.pulsedesk_api.ticket.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import dev.kelvyn.pulsedesk_api.core.exception.custom.InvalidStateTransitionException;
import dev.kelvyn.pulsedesk_api.customer.enums.CustomerStatus;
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
    private Boolean isCritical;

    @Column(name = "ticket_status", nullable = false)
    @Enumerated(value = EnumType.STRING)
    @Setter(value = AccessLevel.NONE)
    private TicketStatus ticketStatus;

    @Column(name = "ticket_complexity_level", nullable = false)
    @Enumerated(value = EnumType.STRING)
    private TicketComplexityLevel ticketComplexityLevel;

    @Column(name = "created_at", nullable = false, updatable = false)
    @Setter(value = AccessLevel.NONE)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private CustomerEntity customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "technician_id")
    private TechnicianEntity technician;

    public void assignTo(TechnicianEntity technicianEntity){
        if(this.ticketStatus == TicketStatus.IN_PROGRESS){
            throw new InvalidStateTransitionException("Esse chamado já está em andamento");
        }

        if(this.ticketStatus != TicketStatus.CREATED){
            throw new InvalidStateTransitionException("Só é possível atribuir um técnico a chamados recém-criados");
        }

        if(!this.customer.getCustomerStatus().equals(CustomerStatus.ACTIVE)){
            throw new InvalidStateTransitionException("O Cliente não é permitido fazer chamados");
        }

        if(technicianEntity == null){
            throw new IllegalArgumentException("O argumento não pode ser nulo");
        }

        if(!Boolean.TRUE.equals(technicianEntity.getActive())){
            throw new InvalidStateTransitionException("O técnico não está ativo no momento");
        }

        if(!technicianEntity.getTechnicianRole().canHandle(this.ticketComplexityLevel)){
            throw new InvalidStateTransitionException("Esse técnico não pode lidar com a complexidade desse chamado devido a complexidade");
        }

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

    public void resumeCall(TechnicianEntity technicianEntity){
        if(this.ticketStatus == TicketStatus.IN_PROGRESS){
            throw new InvalidStateTransitionException("O chamado já está em andamento");
        }

        if (this.ticketStatus != TicketStatus.PAUSED) {
            throw new InvalidStateTransitionException("O chamado precisa estar pausado para continuar com essa ação!");
        }

        if(technicianEntity == null){
            throw new InvalidStateTransitionException("É necessário atribuir um técnico para prosseguir com essa ação.");
        }

        if(!technicianEntity.getTechnicianRole().canHandle(this.ticketComplexityLevel)){
            throw new InvalidStateTransitionException("O técnico precisa ser qualificado para poder atender esse chamado!");
        }

        if(!Boolean.TRUE.equals(technicianEntity.getActive())){
            throw new InvalidStateTransitionException("Precisa ser um técnico ativo!");
        }

        this.technician = technicianEntity;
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
        if(this.ticketStatus == TicketStatus.CANCELED || this.ticketStatus == TicketStatus.FINISHED){
            throw new InvalidStateTransitionException("Não é possivel mudar o nível de complexidade de registros que já forma finalizados ou cancelados");
        }

        if(complexityLevel == null){
            throw new IllegalArgumentException("O nível de complexidade não pode ser nulo");
        }

        if(this.technician == null){
            this.ticketComplexityLevel = complexityLevel;
            return;
        }

        if(!this.technician.getTechnicianRole().canHandle(complexityLevel)){
            // não entendi a correção do changeComplexityLevel que tu sugeriu, a regra para mim tá certa, se a level da complexidade for maior que a do tecnico, a gente tem que tirar ele não?
            if(this.ticketStatus != TicketStatus.PAUSED){
                pauseCall();
            }

            this.technician = null;
            this.ticketComplexityLevel = complexityLevel;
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
}
