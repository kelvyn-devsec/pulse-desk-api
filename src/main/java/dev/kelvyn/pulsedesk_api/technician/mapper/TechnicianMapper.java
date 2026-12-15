package dev.kelvyn.pulsedesk_api.technician.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.MappingConstants.ComponentModel;

import dev.kelvyn.pulsedesk_api.technician.dto.TechnicianRequestCreate;
import dev.kelvyn.pulsedesk_api.technician.dto.TechnicianRequestUpdate;
import dev.kelvyn.pulsedesk_api.technician.dto.TechnicianResponse;
import dev.kelvyn.pulsedesk_api.technician.model.TechnicianEntity;

@Mapper(componentModel = ComponentModel.SPRING)
public interface TechnicianMapper {

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "tickets", ignore = true)
    void createTechnician(TechnicianRequestCreate request, @MappingTarget TechnicianEntity technician);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "tickets", ignore = true)
    void updateTechnician(TechnicianRequestUpdate request, @MappingTarget TechnicianEntity technician);

    TechnicianResponse toResponse(TechnicianEntity technician);
}
