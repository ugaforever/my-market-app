package ru.ugaforever.my_market_app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.ugaforever.my_market_app.entity.Item;
import ru.ugaforever.my_market_app.service.ItemService;

@Controller
@RequestMapping("/items")
public class ItemDetailController {

    /*private final ItemService itemService;

    public ItemDetailController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping("/{id}")
    public String getItemDetails(@PathVariable Long id, Model model) {
        Item item = itemService.findById(id);
        if (item == null) {
            return "redirect:/items";
        }

        // Устанавливаем текущее количество в корзине
        //item.setCount(cart.getItemCount(id));

        model.addAttribute("item", item);
        return "item-detail"; // Имя шаблона (ваш HTML)
    }

    @PostMapping("/{id}")
    public String updateItemInCart(@PathVariable Long id,
                                   @RequestParam String action,
                                   Model model) {
        //cart.updateQuantity(id, action);

        // Перенаправляем обратно на страницу товара
        return "redirect:/items/" + id;
    }*/
}
