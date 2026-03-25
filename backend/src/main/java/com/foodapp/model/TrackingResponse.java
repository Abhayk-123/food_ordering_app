package com.foodapp.model;
public class TrackingResponse {
    private String status, deliveryBoyName;
    private int eta;
    private double deliveryLat, deliveryLng, restaurantLat, restaurantLng, customerLat, customerLng;
    public String getStatus() { return status; }
    public String getDeliveryBoyName() { return deliveryBoyName; }
    public int getEta() { return eta; }
    public double getDeliveryLat() { return deliveryLat; }
    public double getDeliveryLng() { return deliveryLng; }
    public double getRestaurantLat() { return restaurantLat; }
    public double getRestaurantLng() { return restaurantLng; }
    public double getCustomerLat() { return customerLat; }
    public double getCustomerLng() { return customerLng; }
    public void setStatus(String status) { this.status = status; }
    public void setDeliveryBoyName(String name) { this.deliveryBoyName = name; }
    public void setEta(int eta) { this.eta = eta; }
    public void setDeliveryLat(double lat) { this.deliveryLat = lat; }
    public void setDeliveryLng(double lng) { this.deliveryLng = lng; }
    public void setRestaurantLat(double lat) { this.restaurantLat = lat; }
    public void setRestaurantLng(double lng) { this.restaurantLng = lng; }
    public void setCustomerLat(double lat) { this.customerLat = lat; }
    public void setCustomerLng(double lng) { this.customerLng = lng; }
}
