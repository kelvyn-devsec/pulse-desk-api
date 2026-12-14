package dev.kelvyn.pulsedesk_api.technician.dto;

import org.hibernate.validator.constraints.br.CPF;

import dev.kelvyn.pulsedesk_api.technician.enums.TechnicianRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TechnicianRequestCreate {
    @NotBlank(message = "O nome do técnico é obrigatório")
    private String name;

    @NotNull(message = "A idade do técnico é obrigatória")
    private Integer age;

    @NotNull(message = "O cargo do técnico é obrigatório")
    private TechnicianRole technicianRole;

    @NotBlank(message = "A localidade do técnico é obrigatória")
    private String local;

    @NotBlank(message = "O CPF do técnico é obrigatório")
    @CPF(message = "O CPF é invalido.")
    private String cpf;

    @NotBlank(message = "O e-mail do técnico é obrigatório")
    @Email(message = "O e-mail informado é inválido")
    private String email;

    @NotBlank(message = "A senha do técnico é obrigatória")
    private String password;
}
