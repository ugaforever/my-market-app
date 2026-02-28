package ru.ugaforever.my_market_app.controller;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import ru.ugaforever.my_market_app.dto.ItemDto;
import ru.ugaforever.my_market_app.service.CartService;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/items")
    public ModelAndView getItemsCart(Model model) {

        List<ItemDto> itemsCart = cartService.getCartItems();

        ModelAndView modelAndView = new ModelAndView("cart");
        modelAndView.addObject("items", itemsCart);
        modelAndView.addObject("total", cartService.getTotalPrice());

        return modelAndView;
    }
/*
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
