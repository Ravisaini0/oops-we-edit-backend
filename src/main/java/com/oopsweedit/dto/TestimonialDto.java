package com.oopsweedit.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TestimonialDto {
    @NotBlank
    @Size(max = 100)
    private String name;

    @Size(max = 100)
    private String role;

    @NotBlank
    @Size(max = 1000)
    private String text;

    @Min(1)
    @Max(5)
    private Integer rating;

    @Size(max = 10)
    private String avatar;

    private Boolean active;
    private Integer displayOrder;
}
