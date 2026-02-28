package ru.ugaforever.my_market_app.util;

import org.springframework.data.domain.Sort;
import ru.ugaforever.my_market_app.dto.ItemDto;

import java.util.ArrayList;
import java.util.List;

public final class ItemUtils {

    private ItemUtils() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static List<List<ItemDto>> groupItemsForDisplay(List<ItemDto> items, int itemsPerRow){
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
    public static Sort convertToSpringSort(String sortParam) {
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

}
