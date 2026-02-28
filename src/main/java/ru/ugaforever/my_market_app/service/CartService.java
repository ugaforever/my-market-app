package ru.ugaforever.my_market_app.service;

import org.springframework.stereotype.Service;
import ru.ugaforever.my_market_app.entity.Item;
import ru.ugaforever.my_market_app.model.Cart;
import ru.ugaforever.my_market_app.model.CartItem;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CartService {
    // Ключ - id товара, значение - количество в корзине
    private final Map<Long, Integer> cartItems = new ConcurrentHashMap<>();

    // Добавить товар в корзину
    public void addToCart(Long itemId) {
        cartItems.merge(itemId, 1, Integer::sum);
    }

    // Удалить товар из корзины (уменьшить количество)
    public void removeFromCart(Long itemId) {
        cartItems.computeIfPresent(itemId, (id, count) -> {
            if (count <= 1) {
                return null;  // Удаляем товар из корзины
            }
            return count - 1;
        });
    }

    // Получить количество товара в корзине
    public int getCountInCart(Long itemId) {
        return cartItems.getOrDefault(itemId, 0);
    }

    // Получить всю корзину
    public Map<Long, Integer> getCartItems() {
        return new HashMap<>(cartItems);
    }

    // Очистить корзину
    public void clearCart() {
        cartItems.clear();
    }

    // Удалить товар полностью из корзины
    public void removeItemCompletely(Long itemId) {
        cartItems.remove(itemId);
    }

    // Получить общее количество товаров в корзине
    public int getTotalItems() {
        return cartItems.values().stream().mapToInt(Integer::intValue).sum();
    }
}
