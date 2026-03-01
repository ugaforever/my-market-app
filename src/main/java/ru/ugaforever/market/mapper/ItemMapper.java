package ru.ugaforever.market.mapper;

import org.springframework.stereotype.Component;
import ru.ugaforever.market.dto.ItemDto;
import ru.ugaforever.market.entity.Item;

@Component
public class ItemMapper {

    public ItemDto toDto(Item item) {
        return ItemDto.builder()
                .id(item.getId())
                .title(item.getTitle())
                .price(item.getPrice())
                .description(item.getDescription())
                .imgPath(item.getImgPath())
                .build();
    }

    public Item toEntity(ItemDto dto) {
        return Item.builder()
                .id(dto.getId())
                .title(dto.getTitle())
                .price(dto.getPrice())
                .description(dto.getDescription())
                .imgPath(dto.getImgPath())
                .build();
    }
}
