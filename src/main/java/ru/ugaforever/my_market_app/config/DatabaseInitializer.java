package ru.ugaforever.my_market_app.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ru.ugaforever.my_market_app.entity.Item;
import ru.ugaforever.my_market_app.repository.ItemRepository;

import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DatabaseInitializer implements CommandLineRunner {
    private final ItemRepository itemRepository;

    @Override
    public void run(String... args) {
        List<Item> items = Arrays.asList(
                Item.builder().title("Ноутбук").price(50000.0).description("Игровой ноутбук").imgPath("/images/laptop.jpg").build(),
                Item.builder().title("Смартфон").price(30000.0).description("Новый смартфон").imgPath("/images/phone.jpg").build(),
                Item.builder().title("Наушники").price(5000.0).description("Беспроводные").imgPath("/images/headphones.jpg").build()

                // Добавьте 20+ товаров для теста пагинации
        );

        itemRepository.saveAll(items);
        System.out.println("Загружено товаров: " + itemRepository.count());
    }
}
