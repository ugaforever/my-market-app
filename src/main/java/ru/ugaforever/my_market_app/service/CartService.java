package ru.ugaforever.my_market_app.service;

import org.springframework.stereotype.Service;
import ru.ugaforever.my_market_app.entity.Item;
import ru.ugaforever.my_market_app.model.Cart;
import ru.ugaforever.my_market_app.model.CartItem;

@Service
public class CartService {

    private final Cart cart;
    private final ItemService itemService;

    public CartService(Cart cart, ItemService itemService) {
        this.cart = cart;
        this.itemService = itemService;
    }

   /* public void addToCart(Long itemId) {
        Item item = itemService.findById(itemId);
        cart.addItem(item);
    }*/

    public void updateQuantity(Long itemId, String action) {
        cart.updateQuantity(itemId, action);
    }

    public void removeFromCart(Long itemId) {
        cart.removeItem(itemId);
    }

    public Integer getItemCount(Long itemId) {
        return cart.getItemCount(itemId);
    }

    public Cart getCart() {
        return cart;
    }
}
