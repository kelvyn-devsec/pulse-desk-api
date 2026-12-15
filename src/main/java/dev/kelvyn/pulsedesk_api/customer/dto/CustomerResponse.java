package dev.kelvyn.pulsedesk_api.customer.dto;

import java.time.LocalDate;

import dev.kelvyn.pulsedesk_api.customer.enums.CustomerStatus;
import lombok.*;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerResponse {
    private Long id;
    private String name;
    private Integer age;
    private String local;
    private String cpf;
    private String email;
    private CustomerStatus customerStatus;
    private LocalDate createdAt;
}
