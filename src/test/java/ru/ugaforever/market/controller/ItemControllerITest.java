package ru.ugaforever.market.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.ugaforever.market.config.DatabaseInitializer;
import ru.ugaforever.market.service.ItemService;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Import(DatabaseInitializer.class)
@AutoConfigureMockMvc
class ItemControllerITest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getItems() {
    }

    @Test
    void getItemById() {
    }

    @Test
    void handleItemAction() {
    }

    @Test
    void handleItemActionById() {
    }
}