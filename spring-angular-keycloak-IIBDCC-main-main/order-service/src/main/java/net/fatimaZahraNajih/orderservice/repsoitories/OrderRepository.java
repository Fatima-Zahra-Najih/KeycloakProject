package net.fatimaZahraNajih.orderservice.repsoitories;


import net.fatimaZahraNajih.orderservice.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {
}
