package com.webcacanh.controller;

import com.webcacanh.entity.Product;
import com.webcacanh.service.ProductService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping({"/", "/index"})
    public String viewProducts(Model model) {
        model.addAttribute("dsSanPham", productService.getAllProducts());
        return "index";
    }
    // Trang sản phẩm
    @GetMapping("/product/{id}")
    public String viewProductDetail(@PathVariable("id") Long id, Model model) {
    Product product = productService.getProductById(id);
    if (product != null) {
        model.addAttribute("product", product);
        return "product";
    }
    return "redirect:/";

    //Lọc Danh mục sp
}
@GetMapping("/category/{id}")
public String viewProductsByCategory(@PathVariable("id") Long id, Model model) {
    // 1. Lấy danh sách sản phẩm theo Category ID
    List<Product> products = productService.getProductsByCategoryId(id);
    
    // 2. Đẩy danh sách này vào khay "dsSanPham" giống hệt trang chủ
    model.addAttribute("dsSanPham", products); 
    
    // 3. Trả về trang index.html để nó hiển thị danh sách vừa lọc
    return "index"; 
}
}