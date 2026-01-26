package org.kaspi.labmodule2project2.domain.models;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.kaspi.labmodule2project2.domain.enums.DeliveryStatus;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "deliveries")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Delivery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @OneToOne
    @JoinColumn(name = "product_id")
    Product product;

    @Column(name = "address")
    String address;

    @Column(name = "status")
    DeliveryStatus status;
}
