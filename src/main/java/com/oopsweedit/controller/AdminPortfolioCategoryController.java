package com.oopsweedit.controller;

import com.oopsweedit.dto.ApiResponse;
import com.oopsweedit.entity.PortfolioCategory;
import com.oopsweedit.repository.PortfolioCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/categories")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class AdminPortfolioCategoryController {

    private final PortfolioCategoryRepository categoryRepository;

    @GetMapping
    public ResponseEntity<ApiResponse<List<PortfolioCategory>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(categoryRepository.findAllByOrderByDisplayOrderAscNameAsc()));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PortfolioCategory>> create(@RequestBody Map<String, Object> body) {
        String name = normalizeName(body.get("name"));
        if (name == null) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Category name is required"));
        }
        if (categoryRepository.existsByNameIgnoreCase(name)) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Category already exists"));
        }

        PortfolioCategory category = PortfolioCategory.builder()
                .name(name)
                .displayOrder(toInteger(body.get("displayOrder"), 0))
                .active(body.get("active") == null || Boolean.parseBoolean(body.get("active").toString()))
                .build();

        return ResponseEntity.ok(ApiResponse.success("Category created", categoryRepository.save(category)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PortfolioCategory>> update(@PathVariable Long id,
                                                                  @RequestBody Map<String, Object> body) {
        PortfolioCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        if (body.containsKey("name")) {
            String name = normalizeName(body.get("name"));
            if (name == null) {
                return ResponseEntity.badRequest().body(ApiResponse.error("Category name is required"));
            }
            boolean duplicate = categoryRepository.findByNameIgnoreCase(name)
                    .filter(existing -> !existing.getId().equals(id))
                    .isPresent();
            if (duplicate) {
                return ResponseEntity.badRequest().body(ApiResponse.error("Category already exists"));
            }
            category.setName(name);
        }
        if (body.containsKey("displayOrder")) category.setDisplayOrder(toInteger(body.get("displayOrder"), 0));
        if (body.containsKey("active")) category.setActive(Boolean.parseBoolean(body.get("active").toString()));

        return ResponseEntity.ok(ApiResponse.success("Category updated", categoryRepository.save(category)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new RuntimeException("Category not found");
        }
        categoryRepository.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success("Category deleted", null));
    }

    private String normalizeName(Object value) {
        if (value == null) return null;
        String name = value.toString().trim().replaceAll("\\s+", " ");
        return name.isBlank() ? null : name;
    }

    private Integer toInteger(Object value, Integer fallback) {
        if (value == null) return fallback;
        try {
            return Integer.valueOf(value.toString());
        } catch (NumberFormatException ex) {
            return fallback;
        }
    }
}
