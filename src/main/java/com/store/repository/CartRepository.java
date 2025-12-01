package com.store.repository;

import com.store.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {

    /**
     * Найти корзину по ID клиента
     */
    Optional<Cart> findByCustomerId(Long customerId);

    /**
     * Проверить существование корзины для клиента
     */
    boolean existsByCustomerId(Long customerId);

    /**
     * Найти корзину со всеми товарами
     */
    @Query("SELECT c FROM Cart c LEFT JOIN FETCH c.items WHERE c.id = :id")
    Optional<Cart> findByIdWithItems(Long id);

    /**
     * Найти корзину клиента со всеми товарами
     */
    @Query("SELECT c FROM Cart c LEFT JOIN FETCH c.items WHERE c.customer.id = :customerId")
    Optional<Cart> findByCustomerIdWithItems(Long customerId);
}
