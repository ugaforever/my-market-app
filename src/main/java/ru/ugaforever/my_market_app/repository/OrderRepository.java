package ru.ugaforever.my_market_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.ugaforever.my_market_app.entity.Order;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    //List<Order> findByStatus(String status);
    //List<Order> findByOrderDateBetween(LocalDateTime start, LocalDateTime end);
}
