package ru.ugaforever.my_market_app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.ugaforever.my_market_app.service.CartService;

@Controller
@RequestMapping("/cart")
public class CartController {

    /*private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/items")
    public String viewCart(Model model) {
        model.addAttribute("cartItems", cart.getItems().values());
        model.addAttribute("total", cart.getTotalPrice());
        return "cart"; // Страница корзины (нужно создать)
    }

    @PostMapping("/items/{itemId}")
    public String updateCartItem(@PathVariable Long itemId,
                                 @RequestParam String action) {
        cart.updateQuantity(itemId, action);
        return "redirect:/cart/items";
    }

    @DeleteMapping("/items/{itemId}")
    public String removeFromCart(@PathVariable Long itemId) {
        cart.removeItem(itemId);
        return "redirect:/cart/items";
    }*/
}
