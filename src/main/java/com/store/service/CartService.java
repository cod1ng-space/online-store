package com.store.service;

import com.store.dto.AddToCartRequest;
import com.store.dto.CartDto;
import com.store.dto.UpdateCartItemRequest;
import com.store.exception.InsufficientStockException;
import com.store.exception.ResourceNotFoundException;
import com.store.mapper.CartMapper;
import com.store.model.Cart;
import com.store.model.CartItem;
import com.store.model.Customer;
import com.store.model.Product;
import com.store.repository.CartItemRepository;
import com.store.repository.CartRepository;
import com.store.repository.CustomerRepository;
import com.store.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final CartMapper cartMapper;

    /**
     * Получить корзину клиента (создать, если не существует)
     */
    @Transactional(readOnly = true)
    public CartDto getCartByCustomerId(Long customerId) {
        log.info("Getting cart for customer with ID: {}", customerId);
        
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + customerId));
        
        Cart cart = cartRepository.findByCustomerIdWithItems(customerId)
                .orElseGet(() -> createCartForCustomer(customer));
        
        return cartMapper.toDto(cart);
    }

    /**
     * Добавить товар в корзину
     */
    @Transactional
    public CartDto addItemToCart(Long customerId, AddToCartRequest request) {
        log.info("Adding product {} to cart for customer {}", request.getProductId(), customerId);
        
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + customerId));
        
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + request.getProductId()));
        
        if (!product.getActive()) {
            throw new IllegalArgumentException("Product is not available: " + product.getName());
        }
        
        if (product.getStockQuantity() < request.getQuantity()) {
            throw new InsufficientStockException("Insufficient stock for product: " + product.getName());
        }
        
        Cart cart = cartRepository.findByCustomerId(customerId)
                .orElseGet(() -> createCartForCustomer(customer));
        
        final Product finalProduct = product;
        final Cart finalCart = cart;
        
        // Проверить, есть ли уже этот товар в корзине
        CartItem cartItem = cartItemRepository.findByCartIdAndProductId(cart.getId(), request.getProductId())
                .map(existing -> {
                    int newQuantity = existing.getQuantity() + request.getQuantity();
                    if (finalProduct.getStockQuantity() < newQuantity) {
                        throw new InsufficientStockException("Insufficient stock for product: " + finalProduct.getName());
                    }
                    existing.setQuantity(newQuantity);
                    return existing;
                })
                .orElseGet(() -> {
                    CartItem newItem = CartItem.builder()
                            .cart(finalCart)
                            .product(finalProduct)
                            .quantity(request.getQuantity())
                            .build();
                    finalCart.addItem(newItem);
                    return newItem;
                });
        
        cartItemRepository.save(cartItem);
        Cart updatedCart = cartRepository.findByIdWithItems(cart.getId()).orElseThrow();
        
        log.info("Added product {} to cart successfully", request.getProductId());
        return cartMapper.toDto(updatedCart);
    }

    /**
     * Обновить количество товара в корзине
     */
    @Transactional
    public CartDto updateCartItem(Long customerId, Long itemId, UpdateCartItemRequest request) {
        log.info("Updating cart item {} for customer {}", itemId, customerId);
        
        Cart cart = cartRepository.findByCustomerId(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found for customer: " + customerId));
        
        CartItem cartItem = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found with ID: " + itemId));
        
        if (!cartItem.getCart().getId().equals(cart.getId())) {
            throw new IllegalArgumentException("Cart item does not belong to this customer");
        }
        
        Product product = cartItem.getProduct();
        if (product.getStockQuantity() < request.getQuantity()) {
            throw new InsufficientStockException("Insufficient stock for product: " + product.getName());
        }
        
        cartItem.setQuantity(request.getQuantity());
        cartItemRepository.save(cartItem);
        
        cart = cartRepository.findByIdWithItems(cart.getId()).orElseThrow();
        log.info("Cart item {} updated successfully", itemId);
        return cartMapper.toDto(cart);
    }

    /**
     * Удалить товар из корзины
     */
    @Transactional
    public CartDto removeItemFromCart(Long customerId, Long itemId) {
        log.info("Removing item {} from cart for customer {}", itemId, customerId);
        
        Cart cart = cartRepository.findByCustomerId(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found for customer: " + customerId));
        
        CartItem cartItem = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found with ID: " + itemId));
        
        if (!cartItem.getCart().getId().equals(cart.getId())) {
            throw new IllegalArgumentException("Cart item does not belong to this customer");
        }
        
        cart.removeItem(cartItem);
        cartItemRepository.delete(cartItem);
        
        cart = cartRepository.findByIdWithItems(cart.getId()).orElseThrow();
        log.info("Item {} removed from cart successfully", itemId);
        return cartMapper.toDto(cart);
    }

    /**
     * Очистить корзину
     */
    @Transactional
    public void clearCart(Long customerId) {
        log.info("Clearing cart for customer {}", customerId);
        
        Cart cart = cartRepository.findByCustomerId(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found for customer: " + customerId));
        
        cart.clearItems();
        cartItemRepository.deleteByCartId(cart.getId());
        
        log.info("Cart cleared successfully for customer {}", customerId);
    }

    /**
     * Создать пустую корзину для клиента
     */
    @Transactional
    private Cart createCartForCustomer(Customer customer) {
        log.info("Creating new cart for customer {}", customer.getId());
        
        Cart cart = Cart.builder()
                .customer(customer)
                .build();
        
        return cartRepository.save(cart);
    }
}
