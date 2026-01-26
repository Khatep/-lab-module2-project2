package org.kaspi.labmodule2project2.domain.dto;

import org.kaspi.labmodule2project2.domain.enums.DeliveryStatus;

public record DeliveryDto(Long productId, String address, DeliveryStatus status) {}

