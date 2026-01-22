package com.example.demo.dto;

public class CustomerDTO {

    private Long id;
    private String name;
    private String phone;

    // ===== Distance Vision (DV) =====
    private String dvRightSph;
    private String dvRightCyl;
    private String dvRightAxis;

    private String dvLeftSph;
    private String dvLeftCyl;
    private String dvLeftAxis;

    // ===== Near Vision (NV) =====
    private String nvRightSph;
    private String nvRightCyl;
    private String nvRightAxis;

    private String nvLeftSph;
    private String nvLeftCyl;
    private String nvLeftAxis;

    // ===== ADD =====
    private String addRight;
    private String addLeft;

    // ===== Getters & Setters =====
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getDvRightSph() { return dvRightSph; }
    public void setDvRightSph(String v) { this.dvRightSph = v; }

    public String getDvRightCyl() { return dvRightCyl; }
    public void setDvRightCyl(String v) { this.dvRightCyl = v; }

    public String getDvRightAxis() { return dvRightAxis; }
    public void setDvRightAxis(String v) { this.dvRightAxis = v; }

    public String getDvLeftSph() { return dvLeftSph; }
    public void setDvLeftSph(String v) { this.dvLeftSph = v; }

    public String getDvLeftCyl() { return dvLeftCyl; }
    public void setDvLeftCyl(String v) { this.dvLeftCyl = v; }

    public String getDvLeftAxis() { return dvLeftAxis; }
    public void setDvLeftAxis(String v) { this.dvLeftAxis = v; }

    public String getNvRightSph() { return nvRightSph; }
    public void setNvRightSph(String v) { this.nvRightSph = v; }

    public String getNvRightCyl() { return nvRightCyl; }
    public void setNvRightCyl(String v) { this.nvRightCyl = v; }

    public String getNvRightAxis() { return nvRightAxis; }
    public void setNvRightAxis(String v) { this.nvRightAxis = v; }

    public String getNvLeftSph() { return nvLeftSph; }
    public void setNvLeftSph(String v) { this.nvLeftSph = v; }

    public String getNvLeftCyl() { return nvLeftCyl; }
    public void setNvLeftCyl(String v) { this.nvLeftCyl = v; }

    public String getNvLeftAxis() { return nvLeftAxis; }
    public void setNvLeftAxis(String v) { this.nvLeftAxis = v; }

    public String getAddRight() { return addRight; }
    public void setAddRight(String v) { this.addRight = v; }

    public String getAddLeft() { return addLeft; }
    public void setAddLeft(String v) { this.addLeft = v; }
}
