package ru.ugaforever.my_market_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.ugaforever.my_market_app.entity.Item;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
}
