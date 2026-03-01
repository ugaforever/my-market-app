package ru.ugaforever.my_market_app.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.ugaforever.my_market_app.dto.ItemDto;
import ru.ugaforever.my_market_app.entity.Item;
import ru.ugaforever.my_market_app.entity.Order;
import ru.ugaforever.my_market_app.entity.OrderItem;
import ru.ugaforever.my_market_app.model.Cart;
import ru.ugaforever.my_market_app.repository.ItemRepository;
import ru.ugaforever.my_market_app.repository.OrderRepository;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ItemRepository itemRepository;
    private final Cart cartMemory;

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public Order findById(Long id) {
        return orderRepository.findByIdWithItems(id)
                .orElseThrow(() -> new EntityNotFoundException("Заказ с ID " + id + " не найден"));
    }

    public List<Order> findAllWithItems() {
        return orderRepository.findAllWithItems();
    }

    public Long createOrder(List<ItemDto> items) {
        Order order = new Order();

        long totalSum = 0L;

        for (ItemDto itemDto : items) {

            // из БД
            Item item = itemRepository.findById(itemDto.getId())
                    .orElseThrow(() -> new RuntimeException("Товар не найден: " + itemDto.getId()));

            int countInCart = cartMemory.getCount(item.getId());

            OrderItem orderItem = OrderItem.builder()
                    .item(item)                    // ссылка на товар
                    .price(item.getPrice())        // цена на момент заказа
                    .count(countInCart)            // количество товара в корзине
                    .build();

            order.addItem(orderItem);

            totalSum += item.getPrice() * countInCart;
        }

        order.setTotalSum(totalSum);

        Order savedOrder = orderRepository.save(order);

        return savedOrder.getId();
    }
}
