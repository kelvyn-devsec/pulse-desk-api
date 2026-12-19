package dev.kelvyn.pulsedesk_api.technician.dto;

import java.time.Instant;
import dev.kelvyn.pulsedesk_api.technician.enums.TechnicianRole;
import dev.kelvyn.pulsedesk_api.technician.model.TechnicianEntity;

public record TechnicianResponse(
    Long id,
    String name,
    Integer age,
    String local,
    Boolean active,
    TechnicianRole technicianRole,
    String cpf,
    String email,
    Instant createdAt
) {
    public static TechnicianResponse from(TechnicianEntity technician) {
        return new TechnicianResponse(
            technician.getId(),
            technician.getName(),
            technician.getAge(),
            technician.getLocal(),
            technician.getActive(),
            technician.getTechnicianRole(),
            technician.getCpf(),
            technician.getEmail(),
            technician.getCreatedAt()
        );
    }
}
