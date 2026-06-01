package com.oopsweedit.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

@Service
@Slf4j
public class FileStorageService {

    @Value("${app.upload.dir:uploads}")
    private String uploadDir;

    private static final Set<String> ALLOWED_IMAGE_TYPES = Set.of(
        "image/jpeg", "image/png", "image/gif", "image/webp"
    );

    private static final Set<String> ALLOWED_VIDEO_TYPES = Set.of(
        "video/mp4", "video/webm", "video/ogg", "video/mpeg", "video/quicktime"
    );

    public String storeFile(MultipartFile file, String subDir) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File is required");
        }

        String contentType = file.getContentType();

        boolean isImage = ALLOWED_IMAGE_TYPES.contains(contentType);
        boolean isVideo = ALLOWED_VIDEO_TYPES.contains(contentType);

        if (!isImage && !isVideo) {
            throw new IllegalArgumentException("File type not allowed: " + contentType);
        }

        String safeSubDir = sanitizePathSegment(subDir);
        Path uploadRoot = Paths.get(uploadDir).toAbsolutePath().normalize();
        Path uploadPath = uploadRoot.resolve(safeSubDir).normalize();
        if (!uploadPath.startsWith(uploadRoot)) {
            throw new IllegalArgumentException("Invalid upload path");
        }
        Files.createDirectories(uploadPath);

        String originalFilename = file.getOriginalFilename();
        String extension = getSafeExtension(originalFilename);
        String newFilename = UUID.randomUUID() + extension;

        Path filePath = uploadPath.resolve(newFilename);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        log.info("File stored: {}", filePath);
        return "/" + uploadDir + "/" + safeSubDir + "/" + newFilename;
    }

    public void deleteFile(String fileUrl) {
        if (fileUrl == null || fileUrl.isEmpty()) return;
        try {
            Path uploadRoot = Paths.get(uploadDir).toAbsolutePath().normalize();
            Path filePath = Paths.get(fileUrl.substring(1)).toAbsolutePath().normalize();
            if (filePath.startsWith(uploadRoot)) {
                Files.deleteIfExists(filePath);
            }
        } catch (IOException e) {
            log.warn("Could not delete file: {}", fileUrl);
        }
    }

    private String sanitizePathSegment(String segment) {
        if (segment == null || segment.isBlank()) {
            return "general";
        }
        return segment.replaceAll("[^a-zA-Z0-9_-]", "");
    }

    private String getSafeExtension(String originalFilename) {
        if (originalFilename == null || !originalFilename.contains(".")) {
            return "";
        }
        String extension = originalFilename.substring(originalFilename.lastIndexOf('.')).toLowerCase(Locale.ROOT);
        return extension.matches("\\.(jpg|jpeg|png|gif|webp|mp4|webm|ogg|mpeg|mov)") ? extension : "";
    }
}
