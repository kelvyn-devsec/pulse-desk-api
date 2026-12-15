package dev.kelvyn.pulsedesk_api.customer.dto;

import org.hibernate.validator.constraints.br.CPF;

import dev.kelvyn.pulsedesk_api.customer.enums.CustomerStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerRequestCreate {
    @NotBlank(message = "O nome do cliente é obrigatório")
    private String name;

    @NotNull(message = "A idade do cliente é obrigatória")
    private Integer age;

    @NotBlank(message = "A localidade do cliente é obrigatória")
    private String local;

    @NotBlank(message = "O CPF do cliente é obrigatório")
    @CPF(message = "O CPF é inválido")
    private String cpf;

    @NotBlank(message = "O e-mail do cliente é obrigatório")
    @Email(message = "O e-mail informado é inválido")
    private String email;

    @NotBlank(message = "A senha do cliente é obrigatória")
    private String password;

    @NotNull(message = "O status do cliente é obrigatório")
    private CustomerStatus customerStatus;
}
