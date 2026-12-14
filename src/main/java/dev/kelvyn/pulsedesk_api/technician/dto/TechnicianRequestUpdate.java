package dev.kelvyn.pulsedesk_api.technician.dto;

import dev.kelvyn.pulsedesk_api.technician.enums.TechnicianRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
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
public class TechnicianRequestUpdate {
    private String name;

    private Integer age;

    private TechnicianRole technicianRole;

    private String local;

    @Pattern(regexp = "\\d{11}", message = "O CPF deve conter 11 dígitos")
    private String cpf;

    @Email(message = "O e-mail informado é inválido")
    private String email;
}
