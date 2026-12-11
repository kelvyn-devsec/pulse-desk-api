package dev.kelvyn.pulsedesk_api.technician.model;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import dev.kelvyn.pulsedesk_api.technician.enums.TechnicianRole;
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
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "technician")
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class TechnicianEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Setter(value = AccessLevel.NONE)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer age;

    @Column(nullable = false)
    @Enumerated(value = EnumType.STRING)
    private TechnicianRole technicianRole;
    
    @Column(nullable = false)
    private String local;

    @Column(nullable = false, unique = true, length = 11)
    private String cpf;
    
    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(name = "created_at", updatable = false, nullable = false)
    @Setter(value = AccessLevel.NONE)
    private LocalDate createdAt;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "technician")
    @Setter(value = AccessLevel.NONE)
    private Set<TicketEntity> tickets = new HashSet<>();

    @Builder
    public TechnicianEntity(String name, Integer age, TechnicianRole technicianRole, String local, String cpf, String email, String password){
        this.name = name;
        this.age = age;
        this.technicianRole = technicianRole;
        this.local = local;
        this.cpf = cpf;
        this.email = email;
        this.password = password;
    }

    @PrePersist
    private void prePersist(){
        if(this.createdAt == null){
            this.createdAt = LocalDate.now();
        }
    }
}
