package org.kaspi.labmodule2project2.controllers;

import lombok.RequiredArgsConstructor;
import org.kaspi.labmodule2project2.domain.dto.DeliveryDto;
import org.kaspi.labmodule2project2.services.DeliveryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = DeliveryController.PATH)
public class DeliveryController {

    private final DeliveryService deliveryService;
    protected static final String PATH = "api/v1/delivery";

    @GetMapping("/{productId}")
    public ResponseEntity<DeliveryDto> getDeliveryById(@PathVariable Long id) {
        return ResponseEntity.ok(deliveryService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Void> createDelivery(@RequestBody DeliveryDto createDeliveryDto) {
        Long id = deliveryService.createDelivery(createDeliveryDto);
        return ResponseEntity
                .created(URI.create(PATH + "/" + id))
                .build();
    }
}
