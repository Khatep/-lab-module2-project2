package org.kaspi.labmodule2project2.services;

import org.kaspi.labmodule2project2.domain.dto.DeliveryDto;

public interface DeliveryService {
    Long createDelivery(DeliveryDto createDeliveryDto);

    DeliveryDto getById(Long id);
}
