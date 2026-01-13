package org.kaspi.labmodule2project2.repositories;

import org.kaspi.labmodule2project2.domain.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

}
