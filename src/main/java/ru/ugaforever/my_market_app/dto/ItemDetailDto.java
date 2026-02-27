package ru.ugaforever.my_market_app.dto;

import lombok.*;
import ru.ugaforever.my_market_app.entity.Item;

@Value //Immutable DTO (все поля final)
@Builder
public class ItemDetailDto {

    //todo
    /*@NotBlank(message = "Title is required")  // Не пустое и не null
    @Size(min = 3, max = 200, message = "Title must be between 3 and 200 characters")
    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")  // Положительное число
    @DecimalMin(value = "0.01", message = "Price must be at least 0.01")
    @Size(max = 1000, message = "Description cannot exceed 1000 characters")
    @Pattern(regexp = ".*\\.(jpg|jpeg|png|gif)$", message = "Invalid image format")  // Регулярное выражение
    @Min(value = 0, message = "Count must be non-negative")*/

    private Long id;
    private String title;
    private String description;
    private Double price;
    private String imgPath;
    private Integer cartQuantity;

    //Статический фабричный метод
    public static ItemDetailDto fromItem(Item item, Integer cartQuantity) {
        return ItemDetailDto.builder()
                .id(item.getId())
                .title(item.getTitle())
                .description(item.getDescription())
                .price(item.getPrice())
                .imgPath(item.getImgPath())
                .cartQuantity(cartQuantity)
                .build();
    }
}
