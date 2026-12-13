package dev.kelvyn.pulsedesk_api.technician.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.kelvyn.pulsedesk_api.technician.model.TechnicianEntity;

public interface TechnicianRepository extends JpaRepository<TechnicianEntity, Long> {
    
}
