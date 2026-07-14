package com.example.demo.models;

import jakarta.persistence.*;
@Entity
public class Movie {
    @Id
    @GeneratedValue
    private int id;

    private String name;
    private int rating;

    @Column(length = 1000)
    private String description;

    public Movie(String name, int rating, String description) {
        this.name = name;
        this.rating = rating;
        this.description = description;
    }

    public Movie() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
