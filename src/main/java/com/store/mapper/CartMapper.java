package com.store.mapper;

import com.store.dto.CartDto;
import com.store.model.Cart;
import org.mapstruct.*;

import java.math.BigDecimal;

@Mapper(componentModel = "spring", uses = {CartItemMapper.class})
public interface CartMapper {

    @Mapping(target = "customerId", source = "customer.id")
    @Mapping(target = "customerName", expression = "java(cart.getCustomer().getFirstName() + \" \" + cart.getCustomer().getLastName())")
    @Mapping(target = "totalAmount", expression = "java(calculateTotalAmount(cart))")
    @Mapping(target = "totalItems", expression = "java(calculateTotalItems(cart))")
    CartDto toDto(Cart cart);

    @Mapping(target = "customer", ignore = true)
    @Mapping(target = "items", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Cart toEntity(CartDto cartDto);

    default BigDecimal calculateTotalAmount(Cart cart) {
        if (cart.getItems() == null || cart.getItems().isEmpty()) {
            return BigDecimal.ZERO;
        }
        return cart.getItems().stream()
                .map(item -> item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    default Integer calculateTotalItems(Cart cart) {
        if (cart.getItems() == null || cart.getItems().isEmpty()) {
            return 0;
        }
        return cart.getItems().stream()
                .mapToInt(item -> item.getQuantity())
                .sum();
    }
}
