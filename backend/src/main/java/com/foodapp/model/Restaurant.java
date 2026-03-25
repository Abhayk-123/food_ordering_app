package com.foodapp.model;
import jakarta.persistence.*;

@Entity
@Table(name = "restaurants")
public class Restaurant {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;
    private String name, address, phone, cuisine, imageUrl;
    private double rating, minOrder, lat, lng;
    private int deliveryTime;
    private boolean open = true;
    @Enumerated(EnumType.STRING)
    private RestaurantStatus status = RestaurantStatus.PENDING;

    public Long getId() { return id; }
    public User getOwner() { return owner; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public String getCuisine() { return cuisine; }
    public String getImageUrl() { return imageUrl; }
    public double getRating() { return rating; }
    public double getMinOrder() { return minOrder; }
    public double getLat() { return lat; }
    public double getLng() { return lng; }
    public int getDeliveryTime() { return deliveryTime; }
    public boolean isOpen() { return open; }
    public RestaurantStatus getStatus() { return status; }
    public void setId(Long id) { this.id = id; }
    public void setOwner(User owner) { this.owner = owner; }
    public void setName(String name) { this.name = name; }
    public void setAddress(String address) { this.address = address; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setCuisine(String cuisine) { this.cuisine = cuisine; }
    public void setImageUrl(String url) { this.imageUrl = url; }
    public void setRating(double rating) { this.rating = rating; }
    public void setMinOrder(double minOrder) { this.minOrder = minOrder; }
    public void setLat(double lat) { this.lat = lat; }
    public void setLng(double lng) { this.lng = lng; }
    public void setDeliveryTime(int deliveryTime) { this.deliveryTime = deliveryTime; }
    public void setOpen(boolean open) { this.open = open; }
    public void setStatus(RestaurantStatus status) { this.status = status; }
}
