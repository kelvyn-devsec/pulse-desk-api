package dev.kelvyn.pulsedesk_api.customer.dto;

import org.hibernate.validator.constraints.br.CPF;

import dev.kelvyn.pulsedesk_api.customer.enums.CustomerStatus;
import jakarta.validation.constraints.Email;
import lombok.*;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerRequestUpdate {
    private String name;

    private Integer age;

    private String local;

    @CPF(message = "O CPF é inválido")
    private String cpf;

    @Email(message = "O e-mail informado é inválido")
    private String email;

    private String password;

    private CustomerStatus customerStatus;
}
