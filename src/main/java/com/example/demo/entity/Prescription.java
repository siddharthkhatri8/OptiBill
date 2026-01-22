package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "prescription")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Right Eye
    private String rightSph;
    private String rightCyl;
    private String rightAxis;

    // Left Eye
    private String leftSph;
    private String leftCyl;
    private String leftAxis;

    private String pd;
    private LocalDate prescriptionDate;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    public Prescription() {}

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getRightSph() { return rightSph; }
    public void setRightSph(String rightSph) { this.rightSph = rightSph; }

    public String getRightCyl() { return rightCyl; }
    public void setRightCyl(String rightCyl) { this.rightCyl = rightCyl; }

    public String getRightAxis() { return rightAxis; }
    public void setRightAxis(String rightAxis) { this.rightAxis = rightAxis; }

    public String getLeftSph() { return leftSph; }
    public void setLeftSph(String leftSph) { this.leftSph = leftSph; }

    public String getLeftCyl() { return leftCyl; }
    public void setLeftCyl(String leftCyl) { this.leftCyl = leftCyl; }

    public String getLeftAxis() { return leftAxis; }
    public void setLeftAxis(String leftAxis) { this.leftAxis = leftAxis; }

    public String getPd() { return pd; }
    public void setPd(String pd) { this.pd = pd; }

    public LocalDate getPrescriptionDate() { return prescriptionDate; }
    public void setPrescriptionDate(LocalDate prescriptionDate) { this.prescriptionDate = prescriptionDate; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
}
