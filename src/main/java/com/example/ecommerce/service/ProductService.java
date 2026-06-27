package com.example.ecommerce.service;

import com.example.ecommerce.entity.Product;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    private com.example.ecommerce.entity.User getCurrentUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        return userRepository.findByUsername(username).orElseThrow(()->new RuntimeException("User not found"));
    }

    public void saveProduct(Product product) {
        productRepository.save(product);
    }

    public void updateProduct(Product product) {
        User currentUser=getCurrentUser();
        Product existingProduct = productRepository.findById(product.getId()).orElseThrow(()->new RuntimeException("Product not found"));
        productRepository.save(product);
    }

    public void deleteProduct(Product product) {
        User currentUser=getCurrentUser();
        Product existingProduct = productRepository.findById(product.getId()).orElseThrow(()->new RuntimeException("Product not found"));
        productRepository.delete(product);
    }

    public Product findById(Long id) {
        User currentUser=getCurrentUser();
        return productRepository.findByIdAndUser(id,currentUser).orElseThrow(()->new RuntimeException("Product not found"));
    }

    public List<Product> findAll() {
        User currentUser=getCurrentUser();
        return productRepository.findByUser(currentUser);
    }

}
