package ru.ugaforever.market.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import ru.ugaforever.market.config.DatabaseInitializer;
import ru.ugaforever.market.service.CartService;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@Import(DatabaseInitializer.class)
@AutoConfigureMockMvc
class CartControllerITest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CartService cartService;

    @Test
    void testGetItemsCart_ShouldReturnEmptyCart_WhenNoItems() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/cart/items")
                        .contentType(MediaType.TEXT_HTML))
                .andExpect(status().isOk())
                .andExpect(view().name("cart"))
                .andExpect(model().attributeExists("items"))
                .andExpect(model().attributeExists("total"))
                .andExpect(model().attribute("items", hasSize(0)))
                .andExpect(model().attribute("total", is(0.0)));
    }

/*    @Test
    void getItemsCart_ShouldReturnCartWithItems_WhenItemsInCart() throws Exception {
        // Arrange
        MockHttpSession session = new MockHttpSession();

        //нужно через контроллеры с MockHttpSession сначала
        // добавить товары в корзину
        // софрмировать заказ

*//*        cartService.addToCart(1L);
        cartService.addToCart(1L);
        cartService.addToCart(2L);
        cartService.addToCart(2L);*//*

        // Act & Assert
        mockMvc.perform(get("/cart/items")
                        .session(session)
                        .contentType(MediaType.TEXT_HTML))
                .andExpect(status().isOk())
                .andExpect(view().name("cart"))
                .andExpect(model().attributeExists("items"))
                .andExpect(model().attributeExists("total"))
                .andExpect(model().attribute("items", hasSize(2)))
                .andExpect(model().attribute("total", is(1998.0)))
                //id == 1L
                .andExpect(model().attribute("items", hasItem(
                        allOf(
                                hasProperty("id", is(1L)),
                                hasProperty("price", is(333.0))
                        )
                )))
                // //id == 2L
                .andExpect(model().attribute("items", hasItem(
                        allOf(
                                hasProperty("id", is(2L)),
                                hasProperty("price", is(666.0))
                        )
                )));
    }*/

    @Test
    void handleItemActionById() {
    }
}