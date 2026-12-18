package dev.kelvyn.pulsedesk_api.technician.model;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

import org.hibernate.annotations.CreationTimestamp;

import dev.kelvyn.pulsedesk_api.core.exception.custom.InvalidStateTransitionException;
import dev.kelvyn.pulsedesk_api.technician.enums.TechnicianRole;
import dev.kelvyn.pulsedesk_api.ticket.enums.TicketComplexityLevel;
import dev.kelvyn.pulsedesk_api.ticket.model.TicketEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "technician")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class TechnicianEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @EqualsAndHashCode.Include
    private Long id;

    @Setter
    @Column(nullable = false)
    private String name;

    @Setter
    @Column(nullable = false)
    private Integer age;

    @Setter
    @Column(nullable = false)
    private String local;

    @Column(nullable = false)
    private Boolean active;

    @Column(nullable = false)
    @Enumerated(value = EnumType.STRING)
    private TechnicianRole technicianRole;

    @Column(nullable = false, unique = true, length = 11)
    private String cpf;

    @Setter
    @Column(nullable = false, unique = true)
    private String email;

    @Setter
    @Column(nullable = false)
    private String password;

    @Column(name = "created_at", updatable = false, nullable = false)
    @CreationTimestamp
    private Instant createdAt;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "technician")
    private Set<TicketEntity> tickets = new HashSet<>();

    @Builder
    public TechnicianEntity(String name, Integer age, TechnicianRole technicianRole, String local, String cpf, String email, String password){
        this.name = name;
        this.age = age;
        this.technicianRole = technicianRole;
        this.local = local;
        this.cpf = normalizeCpf(cpf);
        this.email = email;
        this.password = password;
        this.active = true;
    }

    public void setCpf(String cpf){
        this.cpf = normalizeCpf(cpf);
    }

    public boolean isActive(){
        return Boolean.TRUE.equals(this.active);
    }

    public boolean canHandle(TicketComplexityLevel complexityLevel){
        return this.technicianRole != null && this.technicianRole.canHandle(complexityLevel);
    }

    public void activate(){
        if(isActive()){
            throw new InvalidStateTransitionException("O técnico já está ativo");
        }
        this.active = true;
    }

    public void deactivate(){
        if(!isActive()){
            throw new InvalidStateTransitionException("O técnico já está inativo");
        }
        this.active = false;
    }

    public void changeRole(TechnicianRole newRole){
        if(newRole == null){
            throw new IllegalArgumentException("O cargo do técnico não pode ser nulo");
        }

        if(newRole == this.technicianRole){
            throw new InvalidStateTransitionException("O técnico já possui o cargo: " + newRole.name());
        }

        this.technicianRole = newRole;
    }

    private static String normalizeCpf(String cpf){
        return cpf == null ? null : cpf.replaceAll("\\D", "");
    }
}
