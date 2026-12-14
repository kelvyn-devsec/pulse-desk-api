package dev.kelvyn.pulsedesk_api.technician.dto;

import java.time.LocalDate;

import dev.kelvyn.pulsedesk_api.technician.enums.TechnicianRole;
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
public class TechnicianResponse {
    private Long id;
    private String name;
    private Integer age;
    private TechnicianRole technicianRole;
    private String local;
    private String cpf;
    private String email;
    private LocalDate createdAt;
}
