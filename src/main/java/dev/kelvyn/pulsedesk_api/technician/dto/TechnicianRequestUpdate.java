package dev.kelvyn.pulsedesk_api.technician.dto;

import org.hibernate.validator.constraints.br.CPF;

import dev.kelvyn.pulsedesk_api.technician.enums.TechnicianRole;
import jakarta.validation.constraints.Email;
import lombok.*;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TechnicianRequestUpdate {
    private String name;

    private Integer age;

    private TechnicianRole technicianRole;

    private String local;

    private Boolean active;

    @CPF
    private String cpf;

    @Email(message = "O e-mail informado é inválido")
    private String email;

    private String password;
}
