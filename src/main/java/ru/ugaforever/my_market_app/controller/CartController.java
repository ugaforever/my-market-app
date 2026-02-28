package ru.ugaforever.my_market_app.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import ru.ugaforever.my_market_app.dto.ItemDto;
import ru.ugaforever.my_market_app.entity.Item;
import ru.ugaforever.my_market_app.service.CartService;

import java.util.List;
import java.util.Map;

@Slf4j  // (log)
@Controller
@RequiredArgsConstructor
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    @GetMapping("/items")
    public ModelAndView getItemsCart(Model model) {

        List<ItemDto> itemsCart = cartService.getCartItems();

        ModelAndView modelAndView = new ModelAndView("cart");
        modelAndView.addObject("items", itemsCart);
        modelAndView.addObject("total", cartService.getTotalPrice());

        return modelAndView;
    }

    /**
     * уменьшение/увеличение количества товара в корзине со страницы корзины
     *
     * POST /cart/items?id=[id]&action=[action]
     *
     * @param id        обязательный параметр, [id] — идентификатор товара
     * @param action    обязательный параметр, объект действия с товаром, [action] — значение MINUS — уменьшить число товаров с id в корзине на один, PLUS — увеличить число товаров с id в корзине на один, DELETE — удалить товар с id из корзины
     * @param model
     * @return
     */
    @PostMapping("/items")
    public ModelAndView handleItemActionById(
            @RequestParam Long id,
            @RequestParam String action,
            Model model) {

        // Обработка действий
        if ("PLUS".equals(action)) {
            cartService.addToCart(id);
        } else if ("MINUS".equals(action)) {
            cartService.removeFromCart(id);
        } else if ("DELETE".equals(action)) {
            cartService.removeAllItems(id);
        }

        return getItemsCart(model);
    }

        /*

    @DeleteMapping("/items/{itemId}")
    public String removeFromCart(@PathVariable Long itemId) {
        cart.removeItem(itemId);
        return "redirect:/cart/items";
    }*/
}
