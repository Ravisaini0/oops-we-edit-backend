package com.oopsweedit.controller;

import com.oopsweedit.dto.ApiResponse;
import com.oopsweedit.entity.PortfolioCategory;
import com.oopsweedit.repository.PortfolioCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class PortfolioCategoryController {

    private final PortfolioCategoryRepository categoryRepository;

    @GetMapping
    public ResponseEntity<ApiResponse<List<PortfolioCategory>>> getCategories() {
        return ResponseEntity.ok(ApiResponse.success(
                categoryRepository.findByActiveTrueOrderByDisplayOrderAscNameAsc()
        ));
    }
}
