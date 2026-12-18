package dev.kelvyn.pulsedesk_api.customer.model;

import java.time.LocalDate;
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
import lombok.*;

@Entity
@Table(name = "customer")
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class CustomerEntity {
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
    private String local;

    @Column(nullable = false, unique = true, length = 11)
    private String cpf;
    @Column(nullable = false, unique = true)
    private String email;
    @Column(nullable = false)
    private String password;

    @Column(nullable = false, name = "customer_status")
    @Enumerated(value = EnumType.STRING)
    private CustomerStatus customerStatus;

    @Column(name = "created_at", nullable = false, updatable = false)
    @Setter(value = AccessLevel.NONE)
    @CreationTimestamp
    private LocalDate createdAt;

    @OneToMany(mappedBy = "customer", fetch = FetchType.LAZY)
    private Set<TicketEntity> tickets = new HashSet<>();

    @Builder
    public CustomerEntity(String name, Integer age, String local, String cpf, String email, String password){
        this.name = name;
        this.age = age;
        this.local = local;
        this.cpf = cpf;
        this.email = email;
        this.password = password;
        this.customerStatus = CustomerStatus.ACTIVE;
    }

    public void updateCustomerStatus(CustomerStatus status){
        if(status == this.customerStatus){
            throw new InvalidStateTransitionException("O status já é: " + status.name());
        }
        this.customerStatus = status;
    }
}
