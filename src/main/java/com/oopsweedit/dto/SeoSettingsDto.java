package com.oopsweedit.dto;

import lombok.Data;

@Data
public class SeoSettingsDto {
    private String siteTitle;
    private String metaDescription;
    private String keywords;
    private String ogTitle;
    private String ogDescription;
    private String googleAnalyticsId;
    private String facebookPixelId;
    private String robotsTxt;
    private String canonicalUrl;
}
