package dev.kelvyn.pulsedesk_api.technician.dto;

import org.hibernate.validator.constraints.br.CPF;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public record TechnicianUpdateRequest(
    String name,
    
    @Min(value = 18, message = "A idade mínima é 18 anos")
    Integer age,
    String local,
    @CPF(message = "O CPF informado é inválido")
    String cpf,
    @Email(message = "O e-mail informado é inválido")
    String email,
    @Size(min = 8, message = "A senha deve ter no mínimo 8 caracteres")
    String password
) {

}