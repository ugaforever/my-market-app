package ru.ugaforever.my_market_app.controller;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import ru.ugaforever.my_market_app.entity.Item;
import ru.ugaforever.my_market_app.service.ItemService;


@Controller
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping({"/items", "/"})
    public String getAllItems(Model model) {
        model.addAttribute("items", itemService.findAll());
        return "items";
    }

    @GetMapping("/items/{id}")
    public String getItemById(@PathVariable Long id, Model model) {
        Item item = itemService.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Товар с ID " + id + " не найден"));

        model.addAttribute("item", item);
        return "item";
    }
}
