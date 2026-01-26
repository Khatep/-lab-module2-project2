package org.kaspi.labmodule2project2.mappers;

import org.kaspi.labmodule2project2.domain.dto.DeliveryDto;
import org.kaspi.labmodule2project2.domain.models.Delivery;

public class DeliveryMapper {

    private DeliveryMapper() {
        // запрет создания экземпляров
    }

    // Entity → DTO
    public static DeliveryDto toDto(Delivery delivery) {
        if (delivery == null) return null;

        return new DeliveryDto(
                delivery.getId(),
                delivery.getAddress(),
                delivery.getStatus()
        );
    }

    // DTO → Entity
    public static Delivery toEntity(DeliveryDto dto) {
        if (dto == null) return null;

        return Delivery.builder()
                .address(dto.address())
                .build();
    }
}
