package com.webcacanh.repository;
import java.util.List;
import com.webcacanh.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    //Lọc danh mục sp
    List<Product> findByCategoryId(Long categoryId);
    
}