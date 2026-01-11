package net.fatimaZahraNajih.orderservice.repsoitories;

import net.fatimaZahraNajih.orderservice.entities.ProductItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductItemRepository extends JpaRepository<ProductItem, Long> {
}
