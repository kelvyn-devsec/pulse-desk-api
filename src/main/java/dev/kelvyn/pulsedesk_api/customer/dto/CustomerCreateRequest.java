package dev.kelvyn.pulsedesk_api.customer.dto;

import org.hibernate.validator.constraints.br.CPF;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CustomerCreateRequest(
    @NotBlank(message = "O nome do cliente é obrigatório")
    String name,

    @NotNull(message = "A idade do cliente é obrigatória")
    @Min(value = 18, message = "A idade mínima é 18 anos")
    Integer age,

    @NotBlank(message = "A localidade do cliente é obrigatória")
    String local,

    @NotBlank(message = "O CPF do cliente é obrigatório")
    @CPF(message = "O CPF informado é inválido")
    String cpf,

    @NotBlank(message = "O e-mail do cliente é obrigatório")
    @Email(message = "O e-mail informado é inválido")
    String email,

    @NotBlank(message = "A senha do cliente é obrigatória")
    @Size(min = 8, message = "A senha deve ter no mínimo 8 caracteres")
    String password
) {}
