package com.store.service;

import com.store.dto.ProductDto;
import com.store.exception.ResourceNotFoundException;
import com.store.mapper.ProductMapper;
import com.store.model.Product;
import com.store.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductMapper productMapper;

    @InjectMocks
    private ProductService productService;

    private Product product;
    private ProductDto productDto;

    @BeforeEach
    void setUp() {
        product = Product.builder()
                .id(1L)
                .name("Test Product")
                .description("Test Description")
                .price(BigDecimal.valueOf(999.99))
                .stockQuantity(10)
                .category("Electronics")
                .active(true)
                .build();

        productDto = ProductDto.builder()
                .id(1L)
                .name("Test Product")
                .description("Test Description")
                .price(BigDecimal.valueOf(999.99))
                .stockQuantity(10)
                .category("Electronics")
                .active(true)
                .build();
    }

    @Test
    void getAllActiveProducts_ShouldReturnActiveProducts() {
        // Arrange
        List<Product> products = Arrays.asList(product);
        List<ProductDto> productDtos = Arrays.asList(productDto);
        when(productRepository.findByActiveTrue()).thenReturn(products);
        when(productMapper.toDtoList(products)).thenReturn(productDtos);

        // Act
        List<ProductDto> result = productService.getAllActiveProducts();

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Test Product", result.get(0).getName());
        verify(productRepository).findByActiveTrue();
    }

    @Test
    void getProductById_WhenProductExists_ShouldReturnProduct() {
        // Arrange
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(productMapper.toDto(product)).thenReturn(productDto);

        // Act
        ProductDto result = productService.getProductById(1L);

        // Assert
        assertNotNull(result);
        assertEquals("Test Product", result.getName());
        verify(productRepository).findById(1L);
    }

    @Test
    void getProductById_WhenProductNotExists_ShouldThrowException() {
        // Arrange
        when(productRepository.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> {
            productService.getProductById(999L);
        });
    }

    @Test
    void createProduct_ShouldReturnCreatedProduct() {
        // Arrange
        when(productMapper.toEntity(productDto)).thenReturn(product);
        when(productRepository.save(any(Product.class))).thenReturn(product);
        when(productMapper.toDto(product)).thenReturn(productDto);

        // Act
        ProductDto result = productService.createProduct(productDto);

        // Assert
        assertNotNull(result);
        assertEquals("Test Product", result.getName());
        verify(productRepository).save(any(Product.class));
    }

    @Test
    void updateStock_ShouldUpdateProductStock() {
        // Arrange
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(productRepository.save(any(Product.class))).thenReturn(product);

        // Act
        productService.updateStock(1L, 5);

        // Assert
        verify(productRepository).save(any(Product.class));
    }

    @Test
    void searchProducts_ShouldReturnMatchingProducts() {
        // Arrange
        List<Product> products = Arrays.asList(product);
        List<ProductDto> productDtos = Arrays.asList(productDto);
        when(productRepository.searchProducts("Test")).thenReturn(products);
        when(productMapper.toDtoList(products)).thenReturn(productDtos);

        // Act
        List<ProductDto> result = productService.searchProducts("Test");

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(productRepository).searchProducts("Test");
    }
}
