package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "bill")
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double frameAmount;
    private double lensAmount;
    private double gst;
    private double totalAmount;
    
    private double discount;
    private double subtotal;


    private LocalDate billDate;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    public Bill() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public double getFrameAmount() { return frameAmount; }
    public void setFrameAmount(double frameAmount) { this.frameAmount = frameAmount; }

    public double getLensAmount() { return lensAmount; }
    public void setLensAmount(double lensAmount) { this.lensAmount = lensAmount; }

    public double getGst() { return gst; }
    public void setGst(double gst) { this.gst = gst; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    
    public double getDiscount() { return discount; }
    public void setDiscount(double discount) { this.discount = discount; }

    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }


    public LocalDate getBillDate() { return billDate; }
    public void setBillDate(LocalDate billDate) { this.billDate = billDate; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
}
