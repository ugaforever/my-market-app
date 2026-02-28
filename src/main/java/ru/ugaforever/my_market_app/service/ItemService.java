package ru.ugaforever.my_market_app.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import ru.ugaforever.my_market_app.dto.ItemDto;
import ru.ugaforever.my_market_app.entity.Item;
import ru.ugaforever.my_market_app.mapper.ItemMapper;
import ru.ugaforever.my_market_app.repository.ItemRepository;
import java.util.List;

@Service
@Transactional
public class ItemService {

    private final ItemRepository itemRepository;
    private final CartService cartService;
    private final ItemMapper itemMapper;

    public ItemService(ItemRepository itemRepository, CartService cartService, ItemMapper itemMapper) {
        this.itemRepository = itemRepository;
        this.cartService = cartService;
        this.itemMapper = itemMapper;
    }

    public Page<ItemDto> findItemsWithFilters(String search, Pageable pageable) {
        Page<Item> page;

        if (StringUtils.hasText(search)) {
            page = itemRepository.findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
                    search, search, pageable);
        } else {
            page = itemRepository.findAll(pageable);
        }

        return page.map(ItemDto::fromEntity);
    }

    public List<Item> findAll() {
        return itemRepository.findAll();
    }

    public Item findById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Товар с ID " + id + " не найден"));
    }

    public Item save(Item item) {
        return itemRepository.save(item);
    }

    public void deleteById(Long id) {
        itemRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return itemRepository.existsById(id);
    }

    // Добавление в корзину
    public void addToCart(Long itemId) {
        // Проверяем, что товар существует
        if (!itemRepository.existsById(itemId)) {
            throw new RuntimeException("Товар не найден: " + itemId);
        }
        //cartService.addToCart(itemId);
    }

    // Удаление из корзины
    public void removeFromCart(Long itemId) {
        //cartService.removeFromCart(itemId);
    }

    // Очистка корзины
/*    public void clearCart() {
        cartService.clearCart();
    }*/

    // Получение всех товаров в корзине
/*    public Map<Long, Integer> getCartItems() {
        return cartService.getCartItems();
    }*/
}
