package com.store.mapper;

import com.store.dto.OrderItemDto;
import com.store.model.OrderItem;
import com.store.model.Product;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-30T18:59:11+0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Ubuntu)"
)
@Component
public class OrderItemMapperImpl implements OrderItemMapper {

    @Override
    public OrderItemDto toDto(OrderItem orderItem) {
        if ( orderItem == null ) {
            return null;
        }

        OrderItemDto.OrderItemDtoBuilder orderItemDto = OrderItemDto.builder();

        orderItemDto.productId( orderItemProductId( orderItem ) );
        orderItemDto.productName( orderItemProductName( orderItem ) );
        orderItemDto.id( orderItem.getId() );
        orderItemDto.quantity( orderItem.getQuantity() );
        orderItemDto.priceAtPurchase( orderItem.getPriceAtPurchase() );
        orderItemDto.subtotal( orderItem.getSubtotal() );

        return orderItemDto.build();
    }

    @Override
    public OrderItem toEntity(OrderItemDto orderItemDto) {
        if ( orderItemDto == null ) {
            return null;
        }

        OrderItem.OrderItemBuilder orderItem = OrderItem.builder();

        orderItem.product( orderItemDtoToProduct( orderItemDto ) );
        orderItem.id( orderItemDto.getId() );
        orderItem.quantity( orderItemDto.getQuantity() );
        orderItem.priceAtPurchase( orderItemDto.getPriceAtPurchase() );
        orderItem.subtotal( orderItemDto.getSubtotal() );

        return orderItem.build();
    }

    @Override
    public List<OrderItemDto> toDtoList(List<OrderItem> orderItems) {
        if ( orderItems == null ) {
            return null;
        }

        List<OrderItemDto> list = new ArrayList<OrderItemDto>( orderItems.size() );
        for ( OrderItem orderItem : orderItems ) {
            list.add( toDto( orderItem ) );
        }

        return list;
    }

    private Long orderItemProductId(OrderItem orderItem) {
        if ( orderItem == null ) {
            return null;
        }
        Product product = orderItem.getProduct();
        if ( product == null ) {
            return null;
        }
        Long id = product.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String orderItemProductName(OrderItem orderItem) {
        if ( orderItem == null ) {
            return null;
        }
        Product product = orderItem.getProduct();
        if ( product == null ) {
            return null;
        }
        String name = product.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    protected Product orderItemDtoToProduct(OrderItemDto orderItemDto) {
        if ( orderItemDto == null ) {
            return null;
        }

        Product.ProductBuilder product = Product.builder();

        product.id( orderItemDto.getProductId() );

        return product.build();
    }
}
