package com.foodapp.model;
public class AuthResponse {
    private String token;
    private long id;
    private String name, email, phone;
    public AuthResponse(String token, long id, String name, String email, String phone) {
        this.token = token; this.id = id; this.name = name; this.email = email; this.phone = phone;
    }
    public String getToken() { return token; }
    public long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
}
