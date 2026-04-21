package com.silkworm.management.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class MulberryField {
    private Long id;
    @NotBlank
    private String name;
    @NotBlank
    private String location;
    @NotNull
    private Double area;

    public MulberryField() {}

    public MulberryField(Long id, String name, String location, Double area) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.area = area;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public Double getArea() { return area; }
    public void setArea(Double area) { this.area = area; }
}
