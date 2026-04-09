package com.webcacanh.controller;

import com.webcacanh.entity.AdminProduct;
import com.webcacanh.service.AdminProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/admin/products")
public class AdminProductController {

    @Autowired
    private AdminProductService adminProductService;

    @GetMapping
    public String showProducts(Model model) {
        List<AdminProduct> products = adminProductService.getAllProducts();
        model.addAttribute("products", products);
        return "admin-add-product";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("product", new AdminProduct());
        return "admin-product-form";
    }

    @PostMapping("/save")
    public String saveProduct(@ModelAttribute("product") AdminProduct product, RedirectAttributes ra) {
        try {
            // Xử lý giá trị <= 0 thành null để tránh lỗi Foreign Key
            if (product.getPromotionId() != null && product.getPromotionId() <= 0) {
                product.setPromotionId(null);
            }

            adminProductService.saveProduct(product);
            ra.addFlashAttribute("success", "Lưu sản phẩm thành công!");

        } catch (DataIntegrityViolationException e) {
            // Lỗi do khóa ngoại không tồn tại
            ra.addFlashAttribute("error", "Lưu thất bại: ID Danh mục (Category) hoặc ID Khuyến mãi không tồn tại!");
            // Quay lại form với dữ liệu đã nhập
            return "redirect:/admin/products/add";
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Đã có lỗi xảy ra: " + e.getMessage());
            return "redirect:/admin/products";
        }

        return "redirect:/admin/products";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model, RedirectAttributes ra) {
        AdminProduct product = adminProductService.getProductById(id);
        if (product == null) {
            ra.addFlashAttribute("error", "Sản phẩm không tồn tại!");
            return "redirect:/admin/products";
        }
        model.addAttribute("product", product);
        return "admin-product-form";
    }

    @PostMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Integer id, RedirectAttributes ra) {
        try {
            adminProductService.deleteProduct(id);
            ra.addFlashAttribute("success", "Xóa sản phẩm thành công!");
        } catch (DataIntegrityViolationException e) {
            ra.addFlashAttribute("error", "Không thể xóa vì sản phẩm này đã có dữ liệu liên kết (ví dụ: Đơn hàng).");
        }
        return "redirect:/admin/products";
    }
}