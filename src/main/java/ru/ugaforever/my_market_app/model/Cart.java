package ru.ugaforever.my_market_app.model;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Корзина хранится в памяти в рамках сессии.
 * После заверсения сессии корзина очищается.
 */

@Component
@SessionScope
@RequiredArgsConstructor
public class Cart {
    private final Map<Long, Integer> cartItems = new ConcurrentHashMap<>();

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

    public boolean isEmpty() {
        return cartItems.isEmpty();
    }

    public Iterable<Long> keySet() {
        return cartItems.keySet();
    }

    public int getCount(Long itemId) {
        return cartItems.getOrDefault(itemId, 0);
    }

    public void clear() {
        cartItems.clear();
    }

    public void remove(Long itemId) {
        cartItems.remove(itemId);
    }
}
