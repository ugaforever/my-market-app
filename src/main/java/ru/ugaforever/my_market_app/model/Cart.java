package ru.ugaforever.my_market_app.model;

import lombok.Data;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;
import ru.ugaforever.my_market_app.entity.Item;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Корзина
 */

@Component  // Spring bean
@SessionScope  // Хранится в сессии пользователя
@Data
public class Cart {
    private Map<Long, CartItem> items = new ConcurrentHashMap<>();
    private Double totalPrice = 0.0;

    public void addItem(Item item) {
        CartItem cartItem = items.get(item.getId());
        if (cartItem == null) {
            cartItem = CartItem.fromItem(item);
            items.put(item.getId(), cartItem);
        } else {
            cartItem.setQuantity(cartItem.getQuantity() + 1);
            cartItem.setTotalPrice(cartItem.getPrice() * cartItem.getQuantity());
        }
        recalcTotal();
    }

    public void removeItem(Long itemId) {
        items.remove(itemId);
        recalcTotal();
    }

    public void updateQuantity(Long itemId, String action) {
        CartItem item = items.get(itemId);
        if (item == null) return;

        switch(action) {
            case "PLUS":
                item.setQuantity(item.getQuantity() + 1);
                break;
            case "MINUS":
                if (item.getQuantity() > 1) {
                    item.setQuantity(item.getQuantity() - 1);
                } else {
                    items.remove(itemId);
                }
                break;
        }

        if (items.containsKey(itemId)) {
            item.setTotalPrice(item.getPrice() * item.getQuantity());
        }
        recalcTotal();
    }

    public Integer getItemCount(Long itemId) {
        CartItem item = items.get(itemId);
        return item != null ? item.getQuantity() : 0;
    }

    private void recalcTotal() {
        totalPrice = items.values().stream()
                .mapToDouble(CartItem::getTotalPrice)
                .sum();
    }

    public void clear() {
        items.clear();
        totalPrice = 0.0;
    }
}
