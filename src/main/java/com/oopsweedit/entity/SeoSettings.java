package com.oopsweedit.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "seo_settings")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SeoSettings {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 200)
    private String siteTitle;

    @Column(length = 500)
    private String metaDescription;

    @Column(columnDefinition = "TEXT")
    private String keywords;

    @Column(length = 200)
    private String ogTitle;

    @Column(length = 500)
    private String ogDescription;

    @Column(length = 100)
    private String googleAnalyticsId;

    @Column(length = 100)
    private String facebookPixelId;

    @Column(columnDefinition = "TEXT")
    private String robotsTxt;

    @Column(length = 200)
    private String canonicalUrl;

    private LocalDateTime updatedAt;

    @PrePersist
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
