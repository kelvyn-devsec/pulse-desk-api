package dev.kelvyn.pulsedesk_api.technician.service;

import org.springframework.stereotype.Service;

import dev.kelvyn.pulsedesk_api.core.exception.custom.NotFoundException;
import dev.kelvyn.pulsedesk_api.technician.dto.TechnicianRequestCreate;
import dev.kelvyn.pulsedesk_api.technician.dto.TechnicianRequestUpdate;
import dev.kelvyn.pulsedesk_api.technician.mapper.TechnicianMapper;
import dev.kelvyn.pulsedesk_api.technician.model.TechnicianEntity;
import dev.kelvyn.pulsedesk_api.technician.repository.TechnicianRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TechnicianService {
    private final TechnicianMapper technicianMapper;
    private final TechnicianRepository technicianRepository;
    
    void create(TechnicianRequestCreate request){
        TechnicianEntity technician = technicianMapper.createTechnician(request);

        technicianRepository.save(technician);
    }

    void update(TechnicianRequestUpdate requiest, Long id){
        TechnicianEntity technician = technicianRepository.findById(id).orElseThrow( () -> new NotFoundException("Não foi possivel encontrar esse técnico!"));

        technicianMapper.updateTechnician(requiest, technician);
    }

    void deactivate(){
        
    }
}
