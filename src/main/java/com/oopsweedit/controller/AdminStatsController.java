package com.oopsweedit.controller;

import com.oopsweedit.dto.ApiResponse;
import com.oopsweedit.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin/stats")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class AdminStatsController {

    private final PortfolioRepository portfolioRepository;
    private final MessageRepository messageRepository;
    private final UserRepository userRepository;
    private final ServiceRepository serviceRepository;

    @GetMapping
    public ResponseEntity<ApiResponse<Map<String, Long>>> getStats() {
        Map<String, Long> stats = Map.of(
            "totalWorks", portfolioRepository.countByActiveTrue(),
            "totalPosts", portfolioRepository.count(),
            "totalUsers", userRepository.count(),
            "messages", messageRepository.count(),
            "unreadMessages", messageRepository.countByReadFalse(),
            "totalServices", serviceRepository.count()
        );
        return ResponseEntity.ok(ApiResponse.success(stats));
    }
}
