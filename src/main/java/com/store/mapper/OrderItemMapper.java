package com.store.mapper;

import com.store.dto.OrderItemDto;
import com.store.model.OrderItem;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderItemMapper {

    @Mapping(source = "product.id", target = "productId")
    @Mapping(source = "product.name", target = "productName")
    OrderItemDto toDto(OrderItem orderItem);

    @Mapping(source = "productId", target = "product.id")
    @Mapping(target = "product.name", ignore = true)
    @Mapping(target = "product.description", ignore = true)
    @Mapping(target = "product.price", ignore = true)
    @Mapping(target = "product.stockQuantity", ignore = true)
    @Mapping(target = "product.category", ignore = true)
    @Mapping(target = "product.imageUrl", ignore = true)
    @Mapping(target = "product.active", ignore = true)
    @Mapping(target = "product.createdAt", ignore = true)
    @Mapping(target = "product.updatedAt", ignore = true)
    @Mapping(target = "order", ignore = true)
    OrderItem toEntity(OrderItemDto orderItemDto);

    List<OrderItemDto> toDtoList(List<OrderItem> orderItems);
}
