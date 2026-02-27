package ru.ugaforever.my_market_app.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * Товар в заказе
 */

@Entity
@Table(name = "order_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", nullable = false)
    private Item item;

    @Column(nullable = false)
    private Integer quantity;

    @Column(name = "price_at_order", nullable = false)
    private Double priceAtOrder;  // Цена на момент заказа

    @Column(name = "item_title", nullable = false)
    private String itemTitle;      // Название на момент заказа

    @Column(name = "total_price", nullable = false)
    private Double totalPrice;     // Общая сумма за позицию

    @PrePersist
    @PreUpdate
    public void calculateTotal() {
        this.totalPrice = this.priceAtOrder * this.quantity;
    }
}