package com.webcacanh.service;

import com.webcacanh.entity.AdminProduct;
import java.util.List;

public interface AdminProductService {
    List<AdminProduct> getAllProducts();

    AdminProduct getProductById(Integer id);

    AdminProduct saveProduct(AdminProduct product);

    void deleteProduct(Integer id);
}