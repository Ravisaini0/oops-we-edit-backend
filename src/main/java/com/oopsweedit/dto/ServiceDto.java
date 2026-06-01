package com.oopsweedit.dto;

import lombok.Data;

@Data
public class ServiceDto {
    private String icon;
    private String title;
    private String description;
    private String price;
    private String color;
    private Boolean active;
    private Integer displayOrder;
}
