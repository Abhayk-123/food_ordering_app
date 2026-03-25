package com.foodapp.model;
import jakarta.persistence.*;

@Entity
@Table(name = "delivery_boys")
public class DeliveryBoy {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name, email, phone;
    private double currentLat, currentLng;
    private boolean online = false;
    @ManyToOne
    @JoinColumn(name = "current_order_id")
    private Order currentOrder;

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public double getCurrentLat() { return currentLat; }
    public double getCurrentLng() { return currentLng; }
    public boolean isOnline() { return online; }
    public Order getCurrentOrder() { return currentOrder; }
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setCurrentLat(double lat) { this.currentLat = lat; }
    public void setCurrentLng(double lng) { this.currentLng = lng; }
    public void setOnline(boolean online) { this.online = online; }
    public void setCurrentOrder(Order order) { this.currentOrder = order; }
}
