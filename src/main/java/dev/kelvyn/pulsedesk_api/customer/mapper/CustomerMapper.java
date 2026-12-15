package dev.kelvyn.pulsedesk_api.customer.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.MappingConstants.ComponentModel;

import dev.kelvyn.pulsedesk_api.customer.dto.CustomerRequestCreate;
import dev.kelvyn.pulsedesk_api.customer.dto.CustomerRequestUpdate;
import dev.kelvyn.pulsedesk_api.customer.dto.CustomerResponse;
import dev.kelvyn.pulsedesk_api.customer.model.CustomerEntity;

@Mapper(componentModel = ComponentModel.SPRING)
public interface CustomerMapper {

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "tickets", ignore = true)
    void createCustomer(CustomerRequestCreate request, @MappingTarget CustomerEntity customer);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "tickets", ignore = true)
    void updateCustomer(CustomerRequestUpdate request, @MappingTarget CustomerEntity customer);

    CustomerResponse toResponse(CustomerEntity customer);
}
