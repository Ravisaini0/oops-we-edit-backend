package com.oopsweedit.controller;

import com.oopsweedit.dto.ApiResponse;
import com.oopsweedit.dto.AuthDtos.*;
import com.oopsweedit.entity.User;
import com.oopsweedit.repository.UserRepository;
import com.oopsweedit.security.JwtUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(401)
                    .body(ApiResponse.error("Invalid email or password"));
        }

        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getRole() != User.Role.ADMIN) {
            return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin only."));
        }

        String token = jwtUtil.generateToken(userDetails, user.getRole().name());
        LoginResponse response = new LoginResponse(token, user.getRole().name(), user.getUsername(), user.getEmail());
        return ResponseEntity.ok(ApiResponse.success("Login successful", response));
    }
}
