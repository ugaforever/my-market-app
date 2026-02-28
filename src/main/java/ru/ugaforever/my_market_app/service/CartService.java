package ru.ugaforever.my_market_app.service;

import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;
import ru.ugaforever.my_market_app.dto.ItemDto;
import ru.ugaforever.my_market_app.entity.Item;
import ru.ugaforever.my_market_app.model.Cart;
import ru.ugaforever.my_market_app.model.CartItem;
import ru.ugaforever.my_market_app.repository.ItemRepository;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * Корзина хранится в памяти в рамках сессии.
 * После заверсения сессии корзина очищается.
 */

@Service
@SessionScope  // Храним корзину в сессии пользователя
public class CartService {
    private final ItemRepository itemRepository;

    private final Map<Long, Integer> cartItems = new ConcurrentHashMap<>();

    public CartService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public void addToCart(Long itemId) {
        cartItems.merge(itemId, 1, Integer::sum);
    }

    public void removeFromCart(Long itemId) {
        cartItems.computeIfPresent(itemId, (id, count) -> {
            if (count <= 1) {
                return null;  // Удаляем товар из корзины
            }
            return count - 1;
        });
    }

    public int getCountInCart(Long itemId) {
        return cartItems.getOrDefault(itemId, 0);
    }

    public List<ItemDto> getCartItems() {
        if (cartItems.isEmpty()) {
            return Collections.emptyList();
        }

        List<Item> items = itemRepository.findAllById(cartItems.keySet());

        return items.stream()
                .map(item -> {
                    Long itemId = item.getId();
                    int quantityInCart = cartItems.getOrDefault(itemId, 0);

                    return ItemDto.builder()
                            .id(itemId)
                            .title(item.getTitle())
                            .description(item.getDescription())
                            .price(item.getPrice())
                            .imgPath(item.getImgPath())
                            .count(quantityInCart)         // количество в корзине
                            .build();
                })
                .collect(Collectors.toList());
    }

    public void clearCart() {
        cartItems.clear();
    }

    public void removeAllItems(Long itemId) {
        cartItems.remove(itemId);
    }

    // Получить общее количество товаров в корзине
    public int getTotalItems() {
        return cartItems.values().stream().mapToInt(Integer::intValue).sum();
    }

    // Получить общую цену товаров в корзине
    public double getTotalPrice() {
        if (cartItems.isEmpty()) {
            return 0.0;
        }

        List<Item> items = itemRepository.findAllById(cartItems.keySet());

        return items.stream()
                .mapToDouble(item -> {
                    double price = item.getPrice().doubleValue();
                    int quantity = cartItems.getOrDefault(item.getId(), 0);
                    return price * quantity;
                })
                .sum();
    }
}
