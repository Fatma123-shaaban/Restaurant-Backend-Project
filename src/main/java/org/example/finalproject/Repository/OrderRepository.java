package org.example.finalproject.Repository;
import org.example.finalproject.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;


public interface OrderRepository extends JpaRepository<Order, Long> {

}

