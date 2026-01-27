package org.kaspi.labmodule2project2.services.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.kaspi.labmodule2project2.domain.dto.DeliveryDto;
import org.kaspi.labmodule2project2.domain.models.Delivery;
import org.kaspi.labmodule2project2.domain.models.Product;
import org.kaspi.labmodule2project2.exceptions.DeliveryNotFoundException;
import org.kaspi.labmodule2project2.exceptions.DuplicateDeliveryException;
import org.kaspi.labmodule2project2.exceptions.ProductNotFoundException;
import org.kaspi.labmodule2project2.mappers.DeliveryMapper;
import org.kaspi.labmodule2project2.repositories.DeliveryRepository;
import org.kaspi.labmodule2project2.repositories.ProductRepository;
import org.kaspi.labmodule2project2.services.DeliveryDeduplicationService;
import org.kaspi.labmodule2project2.services.DeliveryService;
import org.kaspi.labmodule2project2.utils.DeliveryDedupKeyGenerator;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class DeliveryServiceImpl implements DeliveryService {

    private final DeliveryRepository deliveryRepository;
    private final ProductRepository productRepository;
    private final DeliveryDedupKeyGenerator keyGenerator;
    private final DeliveryDeduplicationService dedupService;

    @Transactional
    public Long createDelivery(DeliveryDto createDeliveryDto) {
        String key = keyGenerator.generate(createDeliveryDto);

        if (!dedupService.tryAcquire(key)) {
            throw new DuplicateDeliveryException("Duplicate delivery within 2 seconds");
        }

        Product product = productRepository.findById(createDeliveryDto.productId())
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id " + createDeliveryDto.productId()));

        Delivery delivery = Delivery.builder()
                .address(createDeliveryDto.address())
                .product(product)
                .status(createDeliveryDto.status())
                .build();

        deliveryRepository.save(delivery);
        return delivery.getId();
    }

    @Override
    public DeliveryDto getById(Long id) {
        return deliveryRepository.findById(id)
                .map(DeliveryMapper::toDto)
                .orElseThrow(() -> new DeliveryNotFoundException("Delivery not found with productId " + id));
    }
}
