package ru.ugaforever.my_market_app.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import ru.ugaforever.my_market_app.entity.Order;
import ru.ugaforever.my_market_app.service.OrderService;

import java.util.List;

@Slf4j
@Controller
@RequiredArgsConstructor
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public ModelAndView getOrders(Model model) {

        List<Order> orders = orderService.findAll();

        ModelAndView modelAndView = new ModelAndView("orders");
        //modelAndView.addObject("items", itemsCart);
        //modelAndView.addObject("total", cartService.getTotalPrice());

        return modelAndView;
    }
}
