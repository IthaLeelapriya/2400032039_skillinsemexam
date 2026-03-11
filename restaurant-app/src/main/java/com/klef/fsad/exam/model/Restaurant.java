package com.klef.fsad.exam.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "restaurant")
public class Restaurant {

    @Id
    @Column(name = "restaurant_id", nullable = false)
    private String restaurantId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "date")
    private String date;

    @Column(name = "status")
    private String status;

    @Column(name = "location")
    private String location;

    @Column(name = "cuisine_type")
    private String cuisineType;

    // Constructors
    public Restaurant() {}

    public Restaurant(String restaurantId, String name, String date, String status, String location, String cuisineType) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.location = location;
        this.cuisineType = cuisineType;
    }

    // Getters and Setters
    public String getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(String restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCuisineType() {
        return cuisineType;
    }

    public void setCuisineType(String cuisineType) {
        this.cuisineType = cuisineType;
    }
}
