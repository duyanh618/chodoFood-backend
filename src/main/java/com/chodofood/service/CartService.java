package com.chodofood.service;

import com.chodofood.dto.CartItemDTO;
import com.chodofood.dto.ProductDTO;
import com.chodofood.dto.CategoryDTO;
import com.chodofood.entity.CartItem;
import com.chodofood.entity.Product;
import com.chodofood.entity.User;
import com.chodofood.repository.CartItemRepository;
import com.chodofood.repository.ProductRepository;
import com.chodofood.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartService {
    
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;
    
    public List<CartItemDTO> getCart(Long userId) {
        List<CartItem> cartItems = cartItemRepository.findByUserId(userId);
        
        return cartItems.stream()
            .map(cartItem -> {
                CartItemDTO dto = modelMapper.map(cartItem, CartItemDTO.class);
                
                // Lấy thông tin product
                if (cartItem.getProduct() != null) {
                    Product product = cartItem.getProduct();
                    ProductDTO productDTO = modelMapper.map(product, ProductDTO.class);
                    
                    // Lấy category
                    if (product.getCategory() != null) {
                        CategoryDTO categoryDTO = modelMapper.map(
                            product.getCategory(), 
                            CategoryDTO.class
                        );
                        productDTO.setCategory(categoryDTO);
                    }
                    
                    dto.setProduct(productDTO);
                }
                
                return dto;
            })
            .collect(Collectors.toList());
    }
    
    @Transactional
    public List<CartItemDTO> addToCart(Long userId, Long productId, Integer quantity) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Product product = productRepository.findById(productId)
            .orElseThrow(() -> new RuntimeException("Product not found"));
        
        // Kiểm tra sản phẩm có sẵn không
        if (!product.getIsAvailable()) {
            throw new RuntimeException("Sản phẩm không khả dụng");
        }
        
        // Kiểm tra sản phẩm đã có trong giỏ hàng chưa
        CartItem existingItem = cartItemRepository
            .findByUserIdAndProductId(userId, productId)
            .orElse(null);
        
        if (existingItem != null) {
            // Cập nhật số lượng
            existingItem.setQuantity(existingItem.getQuantity() + quantity);
            cartItemRepository.save(existingItem);
        } else {
            // Thêm mới
            CartItem newItem = new CartItem();
            newItem.setUser(user);
            newItem.setProduct(product);
            newItem.setQuantity(quantity);
            cartItemRepository.save(newItem);
        }
        
        return getCart(userId);
    }
    
    @Transactional
    public List<CartItemDTO> updateCartItem(Long userId, Long cartItemId, Integer quantity) {
        CartItem cartItem = cartItemRepository.findById(cartItemId)
            .orElseThrow(() -> new RuntimeException("Cart item not found"));
        
        // Kiểm tra user có quyền chỉnh sửa
        if (!cartItem.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized to update this cart item");
        }
        
        if (quantity <= 0) {
            // Xóa nếu quantity <= 0
            cartItemRepository.delete(cartItem);
        } else {
            // Cập nhật quantity
            cartItem.setQuantity(quantity);
            cartItemRepository.save(cartItem);
        }
        
        return getCart(userId);
    }
    
    @Transactional
    public List<CartItemDTO> removeFromCart(Long userId, Long cartItemId) {
        CartItem cartItem = cartItemRepository.findById(cartItemId)
            .orElseThrow(() -> new RuntimeException("Cart item not found"));
        
        // Kiểm tra user có quyền xóa
        if (!cartItem.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized to remove this cart item");
        }
        
        cartItemRepository.delete(cartItem);
        return getCart(userId);
    }
    
    @Transactional
    public void clearCart(Long userId) {
        cartItemRepository.deleteByUserId(userId);
    }
    
    public Integer getCartCount(Long userId) {
        return cartItemRepository.countByUserId(userId);
    }
}