package net.fatimaZahraNajih.inventoryservice.repository;

import net.fatimaZahraNajih.inventoryservice.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {
}
