package com.store.mapper;

import com.store.dto.CartItemDto;
import com.store.model.CartItem;
import com.store.model.Product;
import java.math.BigDecimal;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-30T18:59:11+0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Ubuntu)"
)
@Component
public class CartItemMapperImpl implements CartItemMapper {

    @Override
    public CartItemDto toDto(CartItem cartItem) {
        if ( cartItem == null ) {
            return null;
        }

        CartItemDto.CartItemDtoBuilder cartItemDto = CartItemDto.builder();

        cartItemDto.productId( cartItemProductId( cartItem ) );
        cartItemDto.productName( cartItemProductName( cartItem ) );
        cartItemDto.productPrice( cartItemProductPrice( cartItem ) );
        cartItemDto.id( cartItem.getId() );
        cartItemDto.quantity( cartItem.getQuantity() );
        cartItemDto.price( cartItem.getPrice() );
        cartItemDto.addedAt( cartItem.getAddedAt() );

        return cartItemDto.build();
    }

    @Override
    public CartItem toEntity(CartItemDto cartItemDto) {
        if ( cartItemDto == null ) {
            return null;
        }

        CartItem.CartItemBuilder cartItem = CartItem.builder();

        cartItem.id( cartItemDto.getId() );
        cartItem.quantity( cartItemDto.getQuantity() );

        return cartItem.build();
    }

    private Long cartItemProductId(CartItem cartItem) {
        if ( cartItem == null ) {
            return null;
        }
        Product product = cartItem.getProduct();
        if ( product == null ) {
            return null;
        }
        Long id = product.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String cartItemProductName(CartItem cartItem) {
        if ( cartItem == null ) {
            return null;
        }
        Product product = cartItem.getProduct();
        if ( product == null ) {
            return null;
        }
        String name = product.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    private BigDecimal cartItemProductPrice(CartItem cartItem) {
        if ( cartItem == null ) {
            return null;
        }
        Product product = cartItem.getProduct();
        if ( product == null ) {
            return null;
        }
        BigDecimal price = product.getPrice();
        if ( price == null ) {
            return null;
        }
        return price;
    }
}
