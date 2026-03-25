package com.foodapp.model;
public class LocationRequest {
    private double lat, lng;
    public LocationRequest() {}
    public LocationRequest(double lat, double lng) { this.lat = lat; this.lng = lng; }
    public double getLat() { return lat; }
    public double getLng() { return lng; }
    public void setLat(double lat) { this.lat = lat; }
    public void setLng(double lng) { this.lng = lng; }
}
