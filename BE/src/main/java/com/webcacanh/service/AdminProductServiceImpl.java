package com.webcacanh.service;

import com.webcacanh.entity.AdminProduct;
import com.webcacanh.repository.AdminProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional // Đảm bảo an toàn giao dịch database
public class AdminProductServiceImpl implements AdminProductService {

    @Autowired
    private AdminProductRepository adminProductRepository;

    @Override
    public List<AdminProduct> getAllProducts() {
        return adminProductRepository.findAll();
    }

    @Override
    public void deleteProduct(Integer id) {
        if (adminProductRepository.existsById(id)) {
            adminProductRepository.deleteById(id);
        }
    }

    @Override
    public AdminProduct getProductById(Integer id) {
        return adminProductRepository.findById(id).orElse(null);
    }

    @Override
    public AdminProduct saveProduct(AdminProduct product) {
        return adminProductRepository.save(product);
    }
}