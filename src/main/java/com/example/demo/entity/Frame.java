package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "frame")
public class Frame {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String frameName;
    private String brand;
    private double price;
    private int stock;

    public Frame() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFrameName() { return frameName; }
    public void setFrameName(String frameName) { this.frameName = frameName; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}
