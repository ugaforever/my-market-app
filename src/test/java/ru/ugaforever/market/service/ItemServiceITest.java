package ru.ugaforever.market.service;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import ru.ugaforever.market.config.DatabaseInitializer;
import ru.ugaforever.market.dto.ItemDTO;
import ru.ugaforever.market.entity.Item;
import ru.ugaforever.market.util.ItemUtils;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.tuple;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Import(DatabaseInitializer.class)
class ItemServiceITest {

    @Autowired
    private ItemService itemService;

    @Test
    void testFindItemsWithFilters() {
        // Arrange
        Long id = 1L;
        String title = "title";
        String description = "description";
        Item item = Item.builder().id(id).title(title).description(description).price(1.0).build();
        itemService.save(item);

        Sort springTitle = ItemUtils.convertToSpringSort("NO");
        Pageable sortedPageable = PageRequest.of(0, 5, springTitle);

        // Act1
        Page<ItemDTO> result1 = itemService.findItemsWithFilters(title, sortedPageable);

        // Assert1
        assertAll("Проверка Page<ItemDTO>",
                // 1. Проверка самого Page объекта
                () -> assertThat(result1).isNotNull(),

                // 2. Проверка содержимого страницы
                () -> assertThat(result1.getContent())
                        .isNotNull()
                        .hasSize(1)
                        .extracting(ItemDTO::getId, ItemDTO::getTitle, ItemDTO::getDescription)
                        .containsExactly(
                                tuple(id, title, description)
                        ),

                // 3. Проверка пагинации и навигации
                () -> assertThat(result1.getNumber()).isEqualTo(0),
                () -> assertThat(result1.getSize()).isEqualTo(5),
                () -> assertThat(result1.getTotalElements()).isEqualTo(1),
                () -> assertThat(result1.getTotalPages()).isEqualTo(1),
                () -> assertThat(result1.isFirst()).isTrue(),
                () -> assertThat(result1.isLast()).isTrue(),
                () -> assertThat(result1.hasPrevious()).isFalse(),
                () -> assertThat(result1.hasNext()).isFalse()
        );

        // Act2
        Page<ItemDTO> result2 = itemService.findItemsWithFilters(description, sortedPageable);

        // Assert1
        assertAll("Проверка Page<ItemDTO>",
                () -> assertThat(result2).isNotNull(),
                () -> assertThat(result2.getContent())
                        .isNotNull()
                        .hasSize(1)
                        .extracting(ItemDTO::getId, ItemDTO::getTitle, ItemDTO::getDescription)
                        .containsExactly(
                                tuple(id, title, description)
                        ),
                () -> assertThat(result2.getNumber()).isEqualTo(0),
                () -> assertThat(result2.getSize()).isEqualTo(5),
                () -> assertThat(result2.getTotalElements()).isEqualTo(1),
                () -> assertThat(result2.getTotalPages()).isEqualTo(1),
                () -> assertThat(result2.isFirst()).isTrue(),
                () -> assertThat(result2.isLast()).isTrue(),
                () -> assertThat(result2.hasPrevious()).isFalse(),
                () -> assertThat(result2.hasNext()).isFalse()
        );
    }

    @Test
    void testFindById_ShouldReturnItem() {
        // Arrange
        Long id = 1L;
        String title = "title";
        String description = "description";
        Item item = Item.builder().id(id).title(title).description(description).price(1.0).build();
        itemService.save(item);

        // Act
        Item result = itemService.findById(item.getId());

        // Assert
        assertAll("Проверка найденного товара",
                () -> assertThat(result).isNotNull(),
                () -> assertThat(result.getId()).isEqualTo(item.getId()),
                () -> assertThat(result.getTitle()).isEqualTo(title),
                () -> assertThat(result.getDescription()).isEqualTo(description),
                () -> assertThat(result.getPrice()).isEqualByComparingTo(1.0)
        );
    }

    @Test
    void testFindById_ShouldThrowException() {
        // Arrange
        Long nonId = 999L;

        // Act & Assert
        assertThatThrownBy(() -> itemService.findById(nonId))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessage("Товар с ID " + nonId + " не найден");
    }
}