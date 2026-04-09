package com.webcacanh.entity;
import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {
@ManyToOne
@JoinColumn(name = "category_id") // Tên cột trong bảng products ở DB
private Category category;

@OneToMany(mappedBy = "product", fetch = FetchType.EAGER)
private List<ProductImage> images;

@ManyToOne
@JoinColumn(name = "promotion_id")
    private Promotion promotion;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String description;
    private String name;
    private Double price;
    private Integer stock;

    public Product() {}

    // Getter và Setter

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
    public List<ProductImage> getImages() { return images; }
    public void setImages(List<ProductImage> images) { this.images = images; }
    public Promotion getPromotion() { return promotion; }
    public void setPromotion(Promotion promotion) { this.promotion = promotion; }
    public String getDescription() {return description;}
    public void setDescription(String description) {this.description = description;}
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category;
        }
}