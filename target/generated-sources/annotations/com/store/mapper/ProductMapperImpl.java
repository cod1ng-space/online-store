package com.store.mapper;

import com.store.dto.ProductDto;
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
public class ProductMapperImpl implements ProductMapper {

    @Override
    public ProductDto toDto(Product product) {
        if ( product == null ) {
            return null;
        }

        ProductDto.ProductDtoBuilder productDto = ProductDto.builder();

        productDto.id( product.getId() );
        productDto.name( product.getName() );
        productDto.description( product.getDescription() );
        productDto.price( product.getPrice() );
        productDto.stockQuantity( product.getStockQuantity() );
        productDto.category( product.getCategory() );
        productDto.imageUrl( product.getImageUrl() );
        productDto.active( product.getActive() );
        productDto.createdAt( product.getCreatedAt() );
        productDto.updatedAt( product.getUpdatedAt() );

        return productDto.build();
    }

    @Override
    public Product toEntity(ProductDto productDto) {
        if ( productDto == null ) {
            return null;
        }

        Product.ProductBuilder product = Product.builder();

        product.id( productDto.getId() );
        product.name( productDto.getName() );
        product.description( productDto.getDescription() );
        product.price( productDto.getPrice() );
        product.stockQuantity( productDto.getStockQuantity() );
        product.category( productDto.getCategory() );
        product.imageUrl( productDto.getImageUrl() );
        product.active( productDto.getActive() );
        product.createdAt( productDto.getCreatedAt() );
        product.updatedAt( productDto.getUpdatedAt() );

        return product.build();
    }

    @Override
    public List<ProductDto> toDtoList(List<Product> products) {
        if ( products == null ) {
            return null;
        }

        List<ProductDto> list = new ArrayList<ProductDto>( products.size() );
        for ( Product product : products ) {
            list.add( toDto( product ) );
        }

        return list;
    }

    @Override
    public void updateEntityFromDto(ProductDto productDto, Product product) {
        if ( productDto == null ) {
            return;
        }

        if ( productDto.getId() != null ) {
            product.setId( productDto.getId() );
        }
        if ( productDto.getName() != null ) {
            product.setName( productDto.getName() );
        }
        if ( productDto.getDescription() != null ) {
            product.setDescription( productDto.getDescription() );
        }
        if ( productDto.getPrice() != null ) {
            product.setPrice( productDto.getPrice() );
        }
        if ( productDto.getStockQuantity() != null ) {
            product.setStockQuantity( productDto.getStockQuantity() );
        }
        if ( productDto.getCategory() != null ) {
            product.setCategory( productDto.getCategory() );
        }
        if ( productDto.getImageUrl() != null ) {
            product.setImageUrl( productDto.getImageUrl() );
        }
        if ( productDto.getActive() != null ) {
            product.setActive( productDto.getActive() );
        }
        if ( productDto.getCreatedAt() != null ) {
            product.setCreatedAt( productDto.getCreatedAt() );
        }
        if ( productDto.getUpdatedAt() != null ) {
            product.setUpdatedAt( productDto.getUpdatedAt() );
        }
    }
}
