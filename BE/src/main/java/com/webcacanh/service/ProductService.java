package com.webcacanh.service;

import com.webcacanh.entity.Product;
import com.webcacanh.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@SuppressWarnings("unused")
@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    // Tìm id sản phẩm
    @SuppressWarnings("null")
    public Product getProductById(Long id) {
    return productRepository.findById(id).orElse(null);
    
}
    public List<Product> getProductsByCategoryId(Long categoryId) {
    // Gọi đến hàm vừa tạo ở Repository bên trên
    return productRepository.findByCategoryId(categoryId);
}
}