package com.oopsweedit.controller;

import com.oopsweedit.dto.ApiResponse;
import com.oopsweedit.entity.Portfolio;
import com.oopsweedit.repository.PortfolioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/portfolio")
@RequiredArgsConstructor
public class PortfolioController {

    private final PortfolioRepository portfolioRepository;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Portfolio>>> getPortfolio(
            @RequestParam(required = false) String category) {
        List<Portfolio> items;
        if (category != null && !category.isEmpty()) {
            items = portfolioRepository.findByCategoryAndActiveTrueOrderByCreatedAtDesc(category);
        } else {
            items = portfolioRepository.findByActiveTrueOrderByCreatedAtDesc();
        }
        return ResponseEntity.ok(ApiResponse.success(items));
    }

    @PostMapping("/{id}/view")
    public ResponseEntity<ApiResponse<Portfolio>> recordView(@PathVariable Long id) {
        Portfolio item = portfolioRepository.findById(id)
                .filter(Portfolio::getActive)
                .orElseThrow(() -> new RuntimeException("Portfolio item not found"));

        item.setViews((item.getViews() == null ? 0L : item.getViews()) + 1);
        return ResponseEntity.ok(ApiResponse.success(portfolioRepository.save(item)));
    }

    @PostMapping("/{id}/like")
    public ResponseEntity<ApiResponse<Portfolio>> recordLike(@PathVariable Long id) {
        Portfolio item = portfolioRepository.findById(id)
                .filter(Portfolio::getActive)
                .orElseThrow(() -> new RuntimeException("Portfolio item not found"));

        item.setLikes((item.getLikes() == null ? 0L : item.getLikes()) + 1);
        return ResponseEntity.ok(ApiResponse.success(portfolioRepository.save(item)));
    }
}
