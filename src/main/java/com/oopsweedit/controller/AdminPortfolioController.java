package com.oopsweedit.controller;

import com.oopsweedit.dto.ApiResponse;
import com.oopsweedit.entity.Portfolio;
import com.oopsweedit.repository.PortfolioRepository;
import com.oopsweedit.service.FileStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/portfolio")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class AdminPortfolioController {

    private final PortfolioRepository portfolioRepository;
    private final FileStorageService fileStorageService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Portfolio>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(
            portfolioRepository.findAll().stream()
                .sorted((a, b) -> b.getCreatedAt().compareTo(a.getCreatedAt()))
                .toList()
        ));
    }

    @PostMapping("/upload")
    public ResponseEntity<ApiResponse<Portfolio>> upload(
            @RequestParam("file") MultipartFile file,
            @RequestParam("title") String title,
            @RequestParam("category") String category,
            @RequestParam("type") String type,
            @RequestParam(value = "description", required = false) String description) {

        try {
            String fileUrl = fileStorageService.storeFile(file, "portfolio");
            String thumbnailUrl = type.equals("video") ? null : fileUrl;

            Portfolio portfolio = Portfolio.builder()
                    .title(title)
                    .category(category)
                    .type(type)
                    .description(description)
                    .fileUrl(fileUrl)
                    .thumbnailUrl(thumbnailUrl)
                    .fileName(file.getOriginalFilename())
                    .active(true)
                    .build();

            Portfolio saved = portfolioRepository.save(portfolio);
            return ResponseEntity.ok(ApiResponse.success("Work uploaded successfully", saved));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body(ApiResponse.error("File upload failed"));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Portfolio>> update(@PathVariable Long id,
                                                          @RequestBody Map<String, Object> updates) {
        Portfolio portfolio = portfolioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Portfolio item not found"));

        if (updates.containsKey("title")) portfolio.setTitle((String) updates.get("title"));
        if (updates.containsKey("category")) portfolio.setCategory((String) updates.get("category"));
        if (updates.containsKey("type")) portfolio.setType((String) updates.get("type"));
        if (updates.containsKey("description")) portfolio.setDescription((String) updates.get("description"));
        if (updates.containsKey("active")) portfolio.setActive((Boolean) updates.get("active"));
        if (updates.containsKey("views")) portfolio.setViews(Long.valueOf(updates.get("views").toString()));
        if (updates.containsKey("likes")) portfolio.setLikes(Long.valueOf(updates.get("likes").toString()));

        Portfolio saved = portfolioRepository.save(portfolio);
        return ResponseEntity.ok(ApiResponse.success("Updated successfully", saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        Portfolio portfolio = portfolioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Portfolio item not found"));
        fileStorageService.deleteFile(portfolio.getFileUrl());
        portfolioRepository.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success("Deleted successfully", null));
    }
}
