package ru.ugaforever.my_market_app.model;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import ru.ugaforever.my_market_app.entity.Item;

/**
 * Позиция в корзине
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {
    private Long id;
    private String title;
    private Double price;
    private String imgPath;
    private Integer quantity;
    private Double totalPrice;             // общая цена (price * quantity)

    public static CartItem fromItem(Item item) {
        return new CartItem(
                item.getId(),
                item.getTitle(),
                item.getPrice(),
                item.getImgPath(),
                1,
                item.getPrice()
        );
    }

    public Double getTotalPrice() {
        return price * quantity;
    }
}