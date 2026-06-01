package com.oopsweedit.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class MessageDto {
    @NotBlank
    @Size(max = 120)
    private String name;
    @NotBlank @Email
    @Size(max = 160)
    private String email;
    @Size(max = 40)
    private String phone;
    @Size(max = 80)
    private String service;
    @NotBlank
    @Size(max = 2000)
    private String message;
}
