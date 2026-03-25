package com.foodapp.model;
import jakarta.persistence.*;

@Entity
@Table(name = "menu_items")
public class MenuItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "restaurant_id")
    private Restaurant restaurant;
    private String name, description, category, imageUrl;
    private double price;
    private boolean isAvailable = true;

    public Long getId() { return id; }
    public Restaurant getRestaurant() { return restaurant; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public String getImageUrl() { return imageUrl; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return isAvailable; }
    public void setId(Long id) { this.id = id; }
    public void setRestaurant(Restaurant r) { this.restaurant = r; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String desc) { this.description = desc; }
    public void setCategory(String category) { this.category = category; }
    public void setImageUrl(String url) { this.imageUrl = url; }
    public void setPrice(double price) { this.price = price; }
    public void setAvailable(boolean available) { this.isAvailable = available; }
}
