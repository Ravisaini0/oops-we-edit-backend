package com.oopsweedit.controller;

import com.oopsweedit.dto.ApiResponse;
import com.oopsweedit.dto.SeoSettingsDto;
import com.oopsweedit.entity.SeoSettings;
import com.oopsweedit.repository.SeoSettingsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/seo")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class AdminSeoController {

    private final SeoSettingsRepository seoRepository;

    @GetMapping
    public ResponseEntity<ApiResponse<SeoSettings>> get() {
        List<SeoSettings> settings = seoRepository.findAll();
        SeoSettings seo = settings.isEmpty() ? new SeoSettings() : settings.get(0);
        return ResponseEntity.ok(ApiResponse.success(seo));
    }

    @PutMapping
    public ResponseEntity<ApiResponse<SeoSettings>> update(@RequestBody SeoSettingsDto dto) {
        List<SeoSettings> existing = seoRepository.findAll();
        SeoSettings seo = existing.isEmpty() ? new SeoSettings() : existing.get(0);

        if (dto.getSiteTitle() != null) seo.setSiteTitle(dto.getSiteTitle());
        if (dto.getMetaDescription() != null) seo.setMetaDescription(dto.getMetaDescription());
        if (dto.getKeywords() != null) seo.setKeywords(dto.getKeywords());
        if (dto.getOgTitle() != null) seo.setOgTitle(dto.getOgTitle());
        if (dto.getOgDescription() != null) seo.setOgDescription(dto.getOgDescription());
        if (dto.getGoogleAnalyticsId() != null) seo.setGoogleAnalyticsId(dto.getGoogleAnalyticsId());
        if (dto.getFacebookPixelId() != null) seo.setFacebookPixelId(dto.getFacebookPixelId());
        if (dto.getRobotsTxt() != null) seo.setRobotsTxt(dto.getRobotsTxt());
        if (dto.getCanonicalUrl() != null) seo.setCanonicalUrl(dto.getCanonicalUrl());

        return ResponseEntity.ok(ApiResponse.success("SEO updated", seoRepository.save(seo)));
    }
}
