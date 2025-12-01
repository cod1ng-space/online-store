package com.store.service;

import com.store.dto.ProductDto;
import com.store.exception.ResourceNotFoundException;
import com.store.mapper.ProductMapper;
import com.store.model.Product;
import com.store.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public List<ProductDto> getAllProducts() {
        log.debug("Fetching all products");
        List<Product> products = productRepository.findAll();
        return productMapper.toDtoList(products);
    }

    public List<ProductDto> getAllActiveProducts() {
        log.debug("Fetching all active products");
        List<Product> products = productRepository.findByActiveTrue();
        return productMapper.toDtoList(products);
    }

    public ProductDto getProductById(Long id) {
        log.debug("Fetching product with id: {}", id);
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));
        return productMapper.toDto(product);
    }

    public List<ProductDto> getProductsByCategory(String category) {
        log.debug("Fetching products by category: {}", category);
        List<Product> products = productRepository.findByCategoryAndActiveTrue(category);
        return productMapper.toDtoList(products);
    }

    public List<String> getAllCategories() {
        log.debug("Fetching all product categories");
        return productRepository.findAllCategories();
    }

    public List<ProductDto> searchProducts(String keyword) {
        log.debug("Searching products with keyword: {}", keyword);
        List<Product> products = productRepository.searchProducts(keyword);
        return productMapper.toDtoList(products);
    }

    @Transactional
    public ProductDto createProduct(ProductDto productDto) {
        log.debug("Creating new product: {}", productDto.getName());
        Product product = productMapper.toEntity(productDto);
        if (product.getActive() == null) {
            product.setActive(true);
        }
        Product savedProduct = productRepository.save(product);
        log.info("Product created successfully with id: {}", savedProduct.getId());
        return productMapper.toDto(savedProduct);
    }

    @Transactional
    public ProductDto updateProduct(Long id, ProductDto productDto) {
        log.debug("Updating product with id: {}", id);
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));
        
        productMapper.updateEntityFromDto(productDto, existingProduct);
        Product updatedProduct = productRepository.save(existingProduct);
        log.info("Product updated successfully with id: {}", id);
        return productMapper.toDto(updatedProduct);
    }

    @Transactional
    public void deleteProduct(Long id) {
        log.debug("Deleting product with id: {}", id);
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));
        productRepository.delete(product);
        log.info("Product deleted successfully with id: {}", id);
    }

    @Transactional
    public void deactivateProduct(Long id) {
        log.debug("Deactivating product with id: {}", id);
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));
        product.setActive(false);
        productRepository.save(product);
        log.info("Product deactivated successfully with id: {}", id);
    }

    @Transactional
    public void updateStock(Long productId, int quantity) {
        log.debug("Updating stock for product id: {} by quantity: {}", productId, quantity);
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", productId));
        
        int newStock = product.getStockQuantity() + quantity;
        if (newStock < 0) {
            throw new IllegalArgumentException("Stock quantity cannot be negative");
        }
        
        product.setStockQuantity(newStock);
        productRepository.save(product);
        log.info("Stock updated for product id: {}. New stock: {}", productId, newStock);
    }

    public List<ProductDto> getLowStockProducts(int threshold) {
        log.debug("Fetching products with stock below: {}", threshold);
        List<Product> products = productRepository.findLowStockProducts(threshold);
        return productMapper.toDtoList(products);
    }
}
