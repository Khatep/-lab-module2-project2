package org.kaspi.labmodule2project2.repositories;


import org.kaspi.labmodule2project2.domain.models.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeliveryRepository extends JpaRepository<Delivery, Long> {

}
