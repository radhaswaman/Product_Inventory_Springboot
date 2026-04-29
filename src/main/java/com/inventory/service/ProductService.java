package com.inventory.service;

import com.inventory.model.Product;
import com.inventory.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;
    
    // Create a new product
    public Product createProduct(Product product) {
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());
        product.setStatus("ACTIVE");
        return productRepository.save(product);
    }
    
    // Get all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    
    // Get product by ID
    public Optional<Product> getProductById(String id) {
        return productRepository.findById(id);
    }
    
    // Get product by SKU
    public Optional<Product> getProductBySku(String sku) {
        return productRepository.findBySku(sku);
    }
    
    // Get products by category
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }
    
    // Get products by status
    public List<Product> getProductsByStatus(String status) {
        return productRepository.findByStatus(status);
    }
    
    // Search products by name
    public List<Product> searchProductsByName(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }
    
    // Get products within price range
    public List<Product> getProductsByPriceRange(double minPrice, double maxPrice) {
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }
    
    // Update a product
    public Optional<Product> updateProduct(String id, Product productDetails) {
        Optional<Product> existingProduct = productRepository.findById(id);
        
        if (existingProduct.isPresent()) {
            Product product = existingProduct.get();
            
            if (productDetails.getName() != null) {
                product.setName(productDetails.getName());
            }
            if (productDetails.getDescription() != null) {
                product.setDescription(productDetails.getDescription());
            }
            if (productDetails.getPrice() > 0) {
                product.setPrice(productDetails.getPrice());
            }
            if (productDetails.getQuantity() >= 0) {
                product.setQuantity(productDetails.getQuantity());
            }
            if (productDetails.getCategory() != null) {
                product.setCategory(productDetails.getCategory());
            }
            if (productDetails.getSku() != null) {
                product.setSku(productDetails.getSku());
            }
            if (productDetails.getStatus() != null) {
                product.setStatus(productDetails.getStatus());
            }
            
            product.setUpdatedAt(LocalDateTime.now());
            return Optional.of(productRepository.save(product));
        }
        
        return Optional.empty();
    }
    
    // Delete a product
    public boolean deleteProduct(String id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    // Delete all products
    public void deleteAllProducts() {
        productRepository.deleteAll();
    }
    
    // Get total product count
    public long getTotalProductCount() {
        return productRepository.count();
    }
}
