package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "lens")
public class Lens {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String lensType;      // Single Vision, Bifocal, Progressive
    private String brand;
    private String powerRange;    // e.g. -10 to +6
    private double price;
    private int stock;

    public Lens() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLensType() { return lensType; }
    public void setLensType(String lensType) { this.lensType = lensType; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getPowerRange() { return powerRange; }
    public void setPowerRange(String powerRange) { this.powerRange = powerRange; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}
