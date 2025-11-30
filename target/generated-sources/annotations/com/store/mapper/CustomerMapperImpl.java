package com.store.mapper;

import com.store.dto.CustomerDto;
import com.store.model.Customer;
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
public class CustomerMapperImpl implements CustomerMapper {

    @Override
    public CustomerDto toDto(Customer customer) {
        if ( customer == null ) {
            return null;
        }

        CustomerDto.CustomerDtoBuilder customerDto = CustomerDto.builder();

        customerDto.id( customer.getId() );
        customerDto.firstName( customer.getFirstName() );
        customerDto.lastName( customer.getLastName() );
        customerDto.email( customer.getEmail() );
        customerDto.phoneNumber( customer.getPhoneNumber() );
        customerDto.address( customer.getAddress() );
        customerDto.city( customer.getCity() );
        customerDto.postalCode( customer.getPostalCode() );
        customerDto.createdAt( customer.getCreatedAt() );
        customerDto.updatedAt( customer.getUpdatedAt() );

        return customerDto.build();
    }

    @Override
    public Customer toEntity(CustomerDto customerDto) {
        if ( customerDto == null ) {
            return null;
        }

        Customer.CustomerBuilder customer = Customer.builder();

        customer.id( customerDto.getId() );
        customer.firstName( customerDto.getFirstName() );
        customer.lastName( customerDto.getLastName() );
        customer.email( customerDto.getEmail() );
        customer.phoneNumber( customerDto.getPhoneNumber() );
        customer.address( customerDto.getAddress() );
        customer.city( customerDto.getCity() );
        customer.postalCode( customerDto.getPostalCode() );
        customer.createdAt( customerDto.getCreatedAt() );
        customer.updatedAt( customerDto.getUpdatedAt() );

        return customer.build();
    }

    @Override
    public List<CustomerDto> toDtoList(List<Customer> customers) {
        if ( customers == null ) {
            return null;
        }

        List<CustomerDto> list = new ArrayList<CustomerDto>( customers.size() );
        for ( Customer customer : customers ) {
            list.add( toDto( customer ) );
        }

        return list;
    }

    @Override
    public void updateEntityFromDto(CustomerDto customerDto, Customer customer) {
        if ( customerDto == null ) {
            return;
        }

        if ( customerDto.getId() != null ) {
            customer.setId( customerDto.getId() );
        }
        if ( customerDto.getFirstName() != null ) {
            customer.setFirstName( customerDto.getFirstName() );
        }
        if ( customerDto.getLastName() != null ) {
            customer.setLastName( customerDto.getLastName() );
        }
        if ( customerDto.getEmail() != null ) {
            customer.setEmail( customerDto.getEmail() );
        }
        if ( customerDto.getPhoneNumber() != null ) {
            customer.setPhoneNumber( customerDto.getPhoneNumber() );
        }
        if ( customerDto.getAddress() != null ) {
            customer.setAddress( customerDto.getAddress() );
        }
        if ( customerDto.getCity() != null ) {
            customer.setCity( customerDto.getCity() );
        }
        if ( customerDto.getPostalCode() != null ) {
            customer.setPostalCode( customerDto.getPostalCode() );
        }
        if ( customerDto.getCreatedAt() != null ) {
            customer.setCreatedAt( customerDto.getCreatedAt() );
        }
        if ( customerDto.getUpdatedAt() != null ) {
            customer.setUpdatedAt( customerDto.getUpdatedAt() );
        }
    }
}
