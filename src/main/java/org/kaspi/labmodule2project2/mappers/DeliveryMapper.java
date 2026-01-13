package org.kaspi.labmodule2project2.mappers;

import org.kaspi.labmodule2project2.domain.dto.DeliveryDto;
import org.kaspi.labmodule2project2.domain.models.Delivery;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DeliveryMapper {
    DeliveryDto toDto(Delivery delivery);

    Delivery toEntity(DeliveryDto deliveryDto);
}
