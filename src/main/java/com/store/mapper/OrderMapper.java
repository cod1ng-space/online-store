package com.store.mapper;

import com.store.dto.OrderDto;
import com.store.model.Order;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = {OrderItemMapper.class})
public interface OrderMapper {

    @Mapping(source = "customer.id", target = "customerId")
    @Mapping(target = "customerName", expression = "java(order.getCustomer().getFirstName() + \" \" + order.getCustomer().getLastName())")
    @Mapping(source = "customer.email", target = "customerEmail")
    OrderDto toDto(Order order);

    @Mapping(source = "customerId", target = "customer.id")
    @Mapping(target = "customer.firstName", ignore = true)
    @Mapping(target = "customer.lastName", ignore = true)
    @Mapping(target = "customer.email", ignore = true)
    @Mapping(target = "customer.orders", ignore = true)
    @Mapping(target = "customer.address", ignore = true)
    @Mapping(target = "customer.city", ignore = true)
    @Mapping(target = "customer.postalCode", ignore = true)
    @Mapping(target = "customer.phoneNumber", ignore = true)
    @Mapping(target = "customer.createdAt", ignore = true)
    @Mapping(target = "customer.updatedAt", ignore = true)
    Order toEntity(OrderDto orderDto);

    List<OrderDto> toDtoList(List<Order> orders);
}
