package com.store.repository;

import com.store.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    /**
     * Найти все товары в корзине
     */
    List<CartItem> findByCartId(Long cartId);

    /**
     * Найти товар в корзине по ID продукта
     */
    Optional<CartItem> findByCartIdAndProductId(Long cartId, Long productId);

    /**
     * Проверить существование товара в корзине
     */
    boolean existsByCartIdAndProductId(Long cartId, Long productId);

    /**
     * Удалить все товары из корзины
     */
    void deleteByCartId(Long cartId);

    /**
     * Подсчитать количество товаров в корзине
     */
    @Query("SELECT COUNT(ci) FROM CartItem ci WHERE ci.cart.id = :cartId")
    Long countItemsByCartId(Long cartId);
}
