package com.foodapp.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne @JoinColumn(name = "user_id")
    private User user;
    @ManyToOne @JoinColumn(name = "restaurant_id")
    private Restaurant restaurant;
    @ManyToOne @JoinColumn(name = "delivery_boy_id")
    private DeliveryBoy deliveryBoy;
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> orderItems;
    @Enumerated(EnumType.STRING)
    private OrderStatus status = OrderStatus.PLACED;
    private double totalPrice;
    private String address, paymentStatus, razorpayOrderId, deliveryOtp;
    private double customerLat, customerLng;
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        deliveryOtp = String.valueOf((int)(Math.random() * 9000) + 1000);
    }

    public Long getId() { return id; }
    public User getUser() { return user; }
    public Restaurant getRestaurant() { return restaurant; }
    public DeliveryBoy getDeliveryBoy() { return deliveryBoy; }
    public List<OrderItem> getOrderItems() { return orderItems; }
    public OrderStatus getStatus() { return status; }
    public double getTotalPrice() { return totalPrice; }
    public String getAddress() { return address; }
    public String getPaymentStatus() { return paymentStatus; }
    public String getRazorpayOrderId() { return razorpayOrderId; }
    public String getDeliveryOtp() { return deliveryOtp; }
    public double getCustomerLat() { return customerLat; }
    public double getCustomerLng() { return customerLng; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setId(Long id) { this.id = id; }
    public void setUser(User user) { this.user = user; }
    public void setRestaurant(Restaurant r) { this.restaurant = r; }
    public void setDeliveryBoy(DeliveryBoy boy) { this.deliveryBoy = boy; }
    public void setOrderItems(List<OrderItem> items) { this.orderItems = items; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public void setAddress(String address) { this.address = address; }
    public void setPaymentStatus(String ps) { this.paymentStatus = ps; }
    public void setRazorpayOrderId(String id) { this.razorpayOrderId = id; }
    public void setDeliveryOtp(String otp) { this.deliveryOtp = otp; }
    public void setCustomerLat(double lat) { this.customerLat = lat; }
    public void setCustomerLng(double lng) { this.customerLng = lng; }
}
