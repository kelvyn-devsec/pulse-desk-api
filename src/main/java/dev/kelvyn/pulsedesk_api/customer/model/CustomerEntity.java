package dev.kelvyn.pulsedesk_api.customer.model;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

import org.hibernate.annotations.CreationTimestamp;

import dev.kelvyn.pulsedesk_api.core.exception.custom.InvalidStateTransitionException;
import dev.kelvyn.pulsedesk_api.customer.enums.CustomerStatus;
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
@Table(name = "customer")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class CustomerEntity {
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

    @Column(nullable = false, unique = true, length = 11)
    private String cpf;

    @Setter
    @Column(nullable = false, unique = true)
    private String email;

    @Setter
    @Column(nullable = false)
    private String password;

    @Column(nullable = false, name = "customer_status")
    @Enumerated(value = EnumType.STRING)
    private CustomerStatus customerStatus;

    @Column(name = "created_at", nullable = false, updatable = false)
    @CreationTimestamp
    private Instant createdAt;

    @OneToMany(mappedBy = "customer", fetch = FetchType.LAZY)
    private Set<TicketEntity> tickets = new HashSet<>();

    @Builder
    public CustomerEntity(String name, Integer age, String local, String cpf, String email, String password){
        this.name = name;
        this.age = age;
        this.local = local;
        this.cpf = normalizeCpf(cpf);
        this.email = email;
        this.password = password;
        this.customerStatus = CustomerStatus.ACTIVE;
    }

    public void setCpf(String cpf){
        this.cpf = normalizeCpf(cpf);
    }

    public boolean isActive(){
        return this.customerStatus == CustomerStatus.ACTIVE;
    }

    public void updateCustomerStatus(CustomerStatus status){
        if(status == null){
            throw new IllegalArgumentException("O status do cliente não pode ser nulo");
        }

        if(this.customerStatus == CustomerStatus.DELETED){
            throw new InvalidStateTransitionException("Um cliente excluído não pode ter o status alterado");
        }

        if(status == this.customerStatus){
            throw new InvalidStateTransitionException("O status já é: " + status.name());
        }

        this.customerStatus = status;
    }

    private static String normalizeCpf(String cpf){
        return cpf == null ? null : cpf.replaceAll("\\D", "");
    }
}
