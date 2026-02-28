package ru.ugaforever.my_market_app.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import ru.ugaforever.my_market_app.dto.ItemDto;
import ru.ugaforever.my_market_app.entity.Item;
import ru.ugaforever.my_market_app.service.ItemService;

import java.util.ArrayList;
import java.util.List;


@Controller
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    /**
     * Главная страница проекта с витриной товаров, доступная по адресам / и /items.     *
     *
     * GET /?search=[search]&sort=[sort]&pageNumber=[pageNumber]&pageSize=[pageSize]
     * GET /items?search=[search]&sort=[sort]&pageNumber=[pageNumber]&pageSize=[pageSize]
     *
     * @param search        опциональный параметр, [search] — строка для поиска по названию/описанию товара (по умолчанию нет поиска — выводить все товары)
     * @param sort          опциональный параметр, [sort] — способ сортировки товаров: NO — без сортировки (значение по умолчанию), ALPHA — по названию, PRICE — по цене
     * @param pageNumber    опциональный параметр, [pageNumber] — номер текущей страницы с товарами (по умолчанию первая страница — 1)
     * @param pageSize      опциональный параметр, [pageSize] — число товаров на странице с товарами (по умолчанию первая страница — 5)
     * @param model
     * @return
     */
    @GetMapping({"/items", "/"})
     public ModelAndView getItems(
            @RequestParam(required = false) String search,
            @RequestParam(required = false, defaultValue = "NO") String sort,
            @RequestParam(required = false, defaultValue = "1") int pageNumber,
            @RequestParam(required = false, defaultValue = "5") int pageSize,
            Model model) {

        if (pageNumber < 1) {
            pageNumber = 1;
        }

        // Конвертируем строку сортировки в Sort объект Spring Data
        Sort springSort = convertToSpringSort(sort);

        // Создаем новый Pageable с нашей сортировкой
        Pageable sortedPageable = PageRequest.of(
                pageNumber - 1,
                pageSize,
                springSort
        );

        // Получаем страницу товаров через сервис
        Page<ItemDto> itemsPage = itemService.findItemsWithFilters(
                search, sortedPageable);

        // Разбиваем список товаров на ряды по 3 в ряд
        List<List<ItemDto>> itemsRows = groupItemsForDisplay(itemsPage.getContent(), 3);

        // Добавляем информацию о количестве в корзине (в слой SERVICE перенести)
        /*itemsPage.getContent().forEach(item ->
                item.setCount(cart.getItemCount(item.getId()))
        );*/

        ModelAndView modelAndView = new ModelAndView("items");
        modelAndView.addObject("items", itemsRows);
        modelAndView.addObject("paging", itemsPage);
        modelAndView.addObject("search", search);
        modelAndView.addObject("sort", sort);

        return modelAndView;
    }

    /**
     * Уменьшение/увеличение количества товара в корзине со страницы товаров в корзине
     *
     * POST /items?id=[id]&search=[search]&sort=[sort]&pageNumber=[pageNumber]&pageSize=[pageSize]&action=[action]
     *
     * @param id            обязательный параметр, [id] — идентификатор товара
     * @param action        обязательный параметр, объект действия с товаром, [action] — значение MINUS — уменьшить число товаров с id в корзине на один, PLUS — увеличить число товаров с id в корзине на один
     * @param search        опциональный параметр, [search] — строка для поиска по названию/описанию товара (по умолчанию нет поиска — выводить все товары)
     * @param sort          опциональный параметр, [sort] — способ сортировки товаров: NO — без сортировки (значение по умолчанию), ALPHA — по названию, PRICE — по цене
     * @param pageNumber    опциональный параметр, [pageNumber] — номер текущей страницы с товарами (по умолчанию первая страница — 1)
     * @param pageSize      опциональный параметр, [pageSize] — число товаров на странице с товарами (по умолчанию первая страница — 5)
     * @param model
     * @return
     */
    @PostMapping("/items")
    public String handleItemAction(
            @RequestParam Long id,
            @RequestParam String action,
            @RequestParam(required = false) String search,
            @RequestParam(required = false, defaultValue = "NO") String sort,
            @RequestParam(required = false, defaultValue = "1") int pageNumber,
            @RequestParam(required = false, defaultValue = "5") int pageSize,
            Model model) {

        if (pageNumber < 1) {
            pageNumber = 1;
        }

        // Обработка действий (добавить в корзину, убрать и т.д.)
        if ("PLUS".equals(action)) {
            itemService.addToCart(id);
        } else if ("MINUS".equals(action)) {
            itemService.removeFromCart(id);
        }

        // Перенаправляем обратно на страницу с сохранением параметров
        return "redirect:/items?search=" + (search != null ? search : "")
                + "&sort=" + sort
                + "&pageNumber=" + pageNumber
                + "&pageSize=" + pageSize;
    }

    /**
     * Страница с конкретным товаром, доступная по адресу /items/{id}.
     * @param id - товар
     */
    @GetMapping("/items/{id}")
    public ModelAndView getItemById(@PathVariable Long id, Model model) {
        Item item = itemService.findById(id);

        ModelAndView modelAndView = new ModelAndView("item");
        modelAndView.addObject("item", item);

        return modelAndView;
    }



    private List<List<ItemDto>> groupItemsForDisplay(List<ItemDto> items, int itemsPerRow){
        List<List<ItemDto>> rows = new ArrayList<>();
        for (int i = 0; i < items.size(); i += itemsPerRow) {
            int end = Math.min(i + itemsPerRow, items.size());
            List<ItemDto> row = new ArrayList<>(items.subList(i, end));

            while (row.size() < itemsPerRow) {
                row.add(ItemDto.builder()
                        .id(-1L)
                        .title("")
                        .description("")
                        .price(0D)
                        .imgPath("")
                        .count(0)
                        .build());
            }

            rows.add(row);
        }

        return rows;
    }

    /**
     * Конвертация строки сортировки в Sort объект Spring Data
     */
    private Sort convertToSpringSort(String sortParam) {
        if (sortParam == null) {
            return Sort.unsorted();
        }

        //todo Magic string!!
        return switch (sortParam.toUpperCase()) {
            case "ALPHA" -> Sort.by(Sort.Direction.ASC, "title");
            case "PRICE" -> Sort.by(Sort.Direction.ASC, "price");
            default -> Sort.unsorted();
        };
    }




    /*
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
