package com.oopsweedit.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

public class AuthDtos {

    @Data
    public static class LoginRequest {
        @NotBlank @Email
        private String email;
        @NotBlank @Size(min = 8, max = 128)
        private String password;
    }

    @Data
    public static class LoginResponse {
        private String token;
        private String role;
        private String username;
        private String email;

        public LoginResponse(String token, String role, String username, String email) {
            this.token = token;
            this.role = role;
            this.username = username;
            this.email = email;
        }
    }

    @Data
    public static class CreateUserRequest {
        @NotBlank
        private String username;
        @NotBlank @Email
        private String email;
        @NotBlank @Size(min = 12, max = 128)
        private String password;
        private String role;
    }
}
