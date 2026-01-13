package org.kaspi.labmodule2project2.services.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.kaspi.labmodule2project2.domain.dto.DeliveryDto;
import org.kaspi.labmodule2project2.domain.models.Delivery;
import org.kaspi.labmodule2project2.exceptions.DeliveryNotFoundException;
import org.kaspi.labmodule2project2.mappers.DeliveryMapper;
import org.kaspi.labmodule2project2.repositories.DeliveryRepository;
import org.kaspi.labmodule2project2.services.DeliveryService;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class DeliveryServiceImpl implements DeliveryService {

    private final DeliveryRepository deliveryRepository;
    private final DeliveryMapper deliveryMapper;

    @Override
    public Long createDelivery(DeliveryDto createDeliveryDto) {
        Delivery delivery = deliveryMapper.toEntity(createDeliveryDto);
        return deliveryRepository.save(delivery).getId();
    }

    @Override
    public DeliveryDto getById(Long id) {
        return deliveryRepository.findById(id)
                .map(deliveryMapper::toDto)
                .orElseThrow(() -> new DeliveryNotFoundException("Delivery not found with id " + id));
    }
}
