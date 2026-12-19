package dev.kelvyn.pulsedesk_api.technician.dto;

import org.hibernate.validator.constraints.br.CPF;

import dev.kelvyn.pulsedesk_api.technician.enums.TechnicianRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TechnicianCreateRequest(
    @NotBlank(message = "O nome do técnico é obrigatório")
    String name,

    @NotNull(message = "A idade do técnico é obrigatória")
    @Min(value = 18, message = "A idade mínima é 18 anos")
    Integer age,

    @NotBlank(message = "A localidade do técnico é obrigatória")
    String local,

    @CPF(message = "O CPF informado é inválido")
    @NotBlank(message = "O CPF do técnico é obrigatório")
    String cpf,

    @NotBlank(message = "O e-mail do técnico é obrigatório")
    @Email(message = "O e-mail informado é inválido")
    String email,

    @NotBlank(message = "A senha do técnico é obrigatória")
    @Size(min = 8, message = "A senha deve ter no mínimo 8 caracteres")
    String password,

    @NotNull(message = "O cargo do técnico é obrigatório")
    TechnicianRole technicianRole

){

}
