package com.chodofood.service;

import com.chodofood.dto.ProductDTO;
import com.chodofood.dto.CategoryDTO;
import com.chodofood.entity.Product;
import com.chodofood.entity.Category;
import com.chodofood.repository.ProductRepository;
import com.chodofood.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {
    
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;
    
    public List<ProductDTO> getAllProducts() {
        List<Product> products = productRepository.findByIsAvailableTrue();
        return products.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public ProductDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Product not found"));
        
        return convertToDTO(product);
    }
    
    public List<ProductDTO> getProductsByCategory(Long categoryId) {
        List<Product> products = productRepository.findByCategoryId(categoryId);
        return products.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public List<ProductDTO> searchProducts(Long categoryId, String search) {
        List<Product> products = productRepository.searchProducts(categoryId, search);
        return products.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public List<CategoryDTO> getAllCategories() {
       // Chỉ lấy danh sách categories đang active
    List<Category> categories = categoryRepository.findAll();
    
    return categories.stream()
        .map(category -> {
            CategoryDTO dto = modelMapper.map(category, CategoryDTO.class);
            // Không set productCount hoặc set về 0/null
            return dto;
        })
        .collect(Collectors.toList());
    }
    
    private ProductDTO convertToDTO(Product product) {
        ProductDTO dto = modelMapper.map(product, ProductDTO.class);
        
        if (product.getCategory() != null) {
            CategoryDTO categoryDTO = modelMapper.map(product.getCategory(), CategoryDTO.class);
            dto.setCategory(categoryDTO);
        }
        
        return dto;
    }
}