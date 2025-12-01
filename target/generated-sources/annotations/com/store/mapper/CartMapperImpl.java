package com.store.mapper;

import com.store.dto.CartDto;
import com.store.dto.CartItemDto;
import com.store.model.Cart;
import com.store.model.CartItem;
import com.store.model.Customer;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-30T18:59:11+0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Ubuntu)"
)
@Component
public class CartMapperImpl implements CartMapper {

    @Autowired
    private CartItemMapper cartItemMapper;

    @Override
    public CartDto toDto(Cart cart) {
        if ( cart == null ) {
            return null;
        }

        CartDto.CartDtoBuilder cartDto = CartDto.builder();

        cartDto.customerId( cartCustomerId( cart ) );
        cartDto.id( cart.getId() );
        cartDto.items( cartItemListToCartItemDtoList( cart.getItems() ) );
        cartDto.createdAt( cart.getCreatedAt() );
        cartDto.updatedAt( cart.getUpdatedAt() );

        cartDto.customerName( cart.getCustomer().getFirstName() + " " + cart.getCustomer().getLastName() );
        cartDto.totalAmount( calculateTotalAmount(cart) );
        cartDto.totalItems( calculateTotalItems(cart) );

        return cartDto.build();
    }

    @Override
    public Cart toEntity(CartDto cartDto) {
        if ( cartDto == null ) {
            return null;
        }

        Cart.CartBuilder cart = Cart.builder();

        cart.id( cartDto.getId() );

        return cart.build();
    }

    private Long cartCustomerId(Cart cart) {
        if ( cart == null ) {
            return null;
        }
        Customer customer = cart.getCustomer();
        if ( customer == null ) {
            return null;
        }
        Long id = customer.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected List<CartItemDto> cartItemListToCartItemDtoList(List<CartItem> list) {
        if ( list == null ) {
            return null;
        }

        List<CartItemDto> list1 = new ArrayList<CartItemDto>( list.size() );
        for ( CartItem cartItem : list ) {
            list1.add( cartItemMapper.toDto( cartItem ) );
        }

        return list1;
    }
}
