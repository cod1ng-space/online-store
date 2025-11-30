package com.store.mapper;

import com.store.dto.OrderDto;
import com.store.dto.OrderItemDto;
import com.store.model.Customer;
import com.store.model.Order;
import com.store.model.OrderItem;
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
public class OrderMapperImpl implements OrderMapper {

    @Autowired
    private OrderItemMapper orderItemMapper;

    @Override
    public OrderDto toDto(Order order) {
        if ( order == null ) {
            return null;
        }

        OrderDto.OrderDtoBuilder orderDto = OrderDto.builder();

        orderDto.customerId( orderCustomerId( order ) );
        orderDto.customerEmail( orderCustomerEmail( order ) );
        orderDto.id( order.getId() );
        orderDto.totalAmount( order.getTotalAmount() );
        orderDto.status( order.getStatus() );
        orderDto.paymentMethod( order.getPaymentMethod() );
        orderDto.notes( order.getNotes() );
        orderDto.orderItems( orderItemMapper.toDtoList( order.getOrderItems() ) );
        orderDto.createdAt( order.getCreatedAt() );
        orderDto.updatedAt( order.getUpdatedAt() );

        orderDto.customerName( order.getCustomer().getFirstName() + " " + order.getCustomer().getLastName() );

        return orderDto.build();
    }

    @Override
    public Order toEntity(OrderDto orderDto) {
        if ( orderDto == null ) {
            return null;
        }

        Order.OrderBuilder order = Order.builder();

        order.customer( orderDtoToCustomer( orderDto ) );
        order.id( orderDto.getId() );
        order.totalAmount( orderDto.getTotalAmount() );
        order.status( orderDto.getStatus() );
        order.paymentMethod( orderDto.getPaymentMethod() );
        order.notes( orderDto.getNotes() );
        order.orderItems( orderItemDtoListToOrderItemList( orderDto.getOrderItems() ) );
        order.createdAt( orderDto.getCreatedAt() );
        order.updatedAt( orderDto.getUpdatedAt() );

        return order.build();
    }

    @Override
    public List<OrderDto> toDtoList(List<Order> orders) {
        if ( orders == null ) {
            return null;
        }

        List<OrderDto> list = new ArrayList<OrderDto>( orders.size() );
        for ( Order order : orders ) {
            list.add( toDto( order ) );
        }

        return list;
    }

    private Long orderCustomerId(Order order) {
        if ( order == null ) {
            return null;
        }
        Customer customer = order.getCustomer();
        if ( customer == null ) {
            return null;
        }
        Long id = customer.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String orderCustomerEmail(Order order) {
        if ( order == null ) {
            return null;
        }
        Customer customer = order.getCustomer();
        if ( customer == null ) {
            return null;
        }
        String email = customer.getEmail();
        if ( email == null ) {
            return null;
        }
        return email;
    }

    protected Customer orderDtoToCustomer(OrderDto orderDto) {
        if ( orderDto == null ) {
            return null;
        }

        Customer.CustomerBuilder customer = Customer.builder();

        customer.id( orderDto.getCustomerId() );

        return customer.build();
    }

    protected List<OrderItem> orderItemDtoListToOrderItemList(List<OrderItemDto> list) {
        if ( list == null ) {
            return null;
        }

        List<OrderItem> list1 = new ArrayList<OrderItem>( list.size() );
        for ( OrderItemDto orderItemDto : list ) {
            list1.add( orderItemMapper.toEntity( orderItemDto ) );
        }

        return list1;
    }
}
