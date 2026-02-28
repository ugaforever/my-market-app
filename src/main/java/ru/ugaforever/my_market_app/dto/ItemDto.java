package ru.ugaforever.my_market_app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.ugaforever.my_market_app.entity.Item;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ItemDto {

    private Long id;
    private String title;
    private Double price;
    private String description;
    private String imgPath;
    @Builder.Default
    private Integer count = 0;

    public Long id() { return id; }
    public String title() { return title; }
    public String description() { return description; }
    public Double price() { return price; }
    public String imgPath() { return imgPath; }

    public Integer сount() {
        return count != null ? count : 0;
    }

    public void incrementCount() {
        this.count = (this.count == null ? 0 : this.count) + 1;
    }

    public void decrementCount() {
        if (this.count != null && this.count > 0) {
            this.count--;
        }
    }

    public boolean isInCart() {
        return count != null && count > 0;
    }

    public static ItemDto fromEntity(Item item) {
        return ItemDto.builder()
                .id(item.getId())
                .title(item.getTitle())
                .price(item.getPrice())
                .description(item.getDescription())
                .imgPath(item.getImgPath())
                .build();
    }
}
