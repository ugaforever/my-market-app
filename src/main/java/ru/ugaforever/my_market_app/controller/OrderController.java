package ru.ugaforever.my_market_app.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import ru.ugaforever.my_market_app.dto.ItemDto;
import ru.ugaforever.my_market_app.entity.Order;
import ru.ugaforever.my_market_app.service.CartService;
import ru.ugaforever.my_market_app.service.OrderService;

import java.util.List;

@Slf4j
@Controller
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final CartService cartService;

    /**
     * Эндпоинт получения страницы со списком заказов
     *
     * @param model
     * @return
     */
    @GetMapping("/orders")
    public ModelAndView getOrders(Model model) {

        List<Order> orders = orderService.findAllWithItems();

        ModelAndView modelAndView = new ModelAndView("orders");
        modelAndView.addObject("orders", orders);

        return modelAndView;
    }

    /**
     * Эндпоинт получения страницы заказа
     *
     * @param id            идентификатор заказа
     * @param newOrder      опциональный параметр, true если совершён переход с кнопки покупки товаров (по умолчанию false)
     * @param model
     * @return
     */
    @GetMapping("/orders/{id}")
    public ModelAndView getOrderById(
            @PathVariable Long id,
            @RequestParam (required = false, defaultValue = "false")  Boolean newOrder,
            Model model) {

        Order order = orderService.findById(id);

        ModelAndView modelAndView = new ModelAndView("order");
        modelAndView.addObject("order", order);

        return modelAndView;
    }

    /**
     * Эндпоинт совершения заказа
     *
     * @return
     */
    @PostMapping("/buy")
    public String createOrderFromCart(){
        List<ItemDto> itemsCart = cartService.getCartItems();

        if (itemsCart.isEmpty()) {
            throw new IllegalStateException("Корзина пуста");
        }

        //создаем новый заказ
        long id = orderService.createOrder(itemsCart);

        //очищаем корзину
        cartService.clearCart();

        return "redirect:/orders/" + id + "?newOrder=true";
    }
}
