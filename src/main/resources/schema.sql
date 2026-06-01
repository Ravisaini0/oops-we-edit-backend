-- =============================================================
-- OOPS! WE-EDIT - MySQL Database Schema
-- Run this once to create the database
-- Spring Boot (ddl-auto=update) will auto-create tables
-- =============================================================

-- Create database
CREATE DATABASE IF NOT EXISTS oops_weedit
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE oops_weedit;

-- =============================================================
-- USERS TABLE
-- =============================================================
CREATE TABLE IF NOT EXISTS users (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    username    VARCHAR(50)  NOT NULL UNIQUE,
    email       VARCHAR(100) NOT NULL UNIQUE,
    password    VARCHAR(255) NOT NULL,   -- BCrypt hashed
    role        ENUM('ADMIN','USER') NOT NULL DEFAULT 'USER',
    active      TINYINT(1) NOT NULL DEFAULT 1,
    created_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_email (email)
) ENGINE=InnoDB;

-- =============================================================
-- PORTFOLIO TABLE
-- =============================================================
CREATE TABLE IF NOT EXISTS portfolio (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    title          VARCHAR(200) NOT NULL,
    category       VARCHAR(50)  NOT NULL,  -- Posters, Reels, Shorts, Thumbnails, Logos
    type           VARCHAR(20)  NOT NULL,  -- image, video
    description    TEXT,
    file_url       VARCHAR(500),
    thumbnail_url  VARCHAR(500),
    file_name      VARCHAR(200),
    views          BIGINT NOT NULL DEFAULT 0,
    likes          BIGINT NOT NULL DEFAULT 0,
    active         TINYINT(1) NOT NULL DEFAULT 1,
    created_at     DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at     DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_category (category),
    INDEX idx_active (active),
    INDEX idx_created (created_at DESC)
) ENGINE=InnoDB;

-- =============================================================
-- PORTFOLIO CATEGORIES TABLE
-- =============================================================
CREATE TABLE IF NOT EXISTS portfolio_categories (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    name           VARCHAR(80) NOT NULL UNIQUE,
    display_order  INT NOT NULL DEFAULT 0,
    active         TINYINT(1) NOT NULL DEFAULT 1,
    created_at     DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at     DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_active_order (active, display_order)
) ENGINE=InnoDB;

-- =============================================================
-- SERVICES TABLE
-- =============================================================
CREATE TABLE IF NOT EXISTS services (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    icon           VARCHAR(10),
    title          VARCHAR(100) NOT NULL,
    description    VARCHAR(500),
    price          VARCHAR(50),
    color          VARCHAR(30),
    active         TINYINT(1) NOT NULL DEFAULT 1,
    display_order  INT NOT NULL DEFAULT 0,
    created_at     DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_order (display_order)
) ENGINE=InnoDB;

-- =============================================================
-- MESSAGES TABLE
-- =============================================================
CREATE TABLE IF NOT EXISTS messages (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    sender_name  VARCHAR(100) NOT NULL,
    email        VARCHAR(100) NOT NULL,
    phone        VARCHAR(20),
    service      VARCHAR(100),
    message      TEXT NOT NULL,
    is_read      TINYINT(1) NOT NULL DEFAULT 0,
    created_at   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_is_read (is_read),
    INDEX idx_created (created_at DESC)
) ENGINE=InnoDB;

-- =============================================================
-- SEO SETTINGS TABLE
-- =============================================================
CREATE TABLE IF NOT EXISTS seo_settings (
    id                  BIGINT AUTO_INCREMENT PRIMARY KEY,
    site_title          VARCHAR(200),
    meta_description    VARCHAR(500),
    keywords            TEXT,
    og_title            VARCHAR(200),
    og_description      VARCHAR(500),
    google_analytics_id VARCHAR(100),
    facebook_pixel_id   VARCHAR(100),
    robots_txt          TEXT,
    canonical_url       VARCHAR(200),
    updated_at          DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- =============================================================
-- TESTIMONIALS TABLE
-- =============================================================
CREATE TABLE IF NOT EXISTS testimonials (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    name           VARCHAR(100) NOT NULL,
    role           VARCHAR(100),
    text           VARCHAR(1000) NOT NULL,
    rating         INT NOT NULL DEFAULT 5,
    avatar         VARCHAR(10),
    active         TINYINT(1) NOT NULL DEFAULT 1,
    display_order  INT NOT NULL DEFAULT 0,
    created_at     DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at     DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_active_order (active, display_order)
) ENGINE=InnoDB;

-- Admin users are seeded through environment variables in DataInitializer.
