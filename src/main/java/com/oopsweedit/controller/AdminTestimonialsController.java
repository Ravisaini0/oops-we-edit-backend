package com.oopsweedit.controller;

import com.oopsweedit.dto.ApiResponse;
import com.oopsweedit.dto.TestimonialDto;
import com.oopsweedit.entity.Testimonial;
import com.oopsweedit.repository.TestimonialRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/api/admin/testimonials")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class AdminTestimonialsController {

    private final TestimonialRepository testimonialRepository;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Testimonial>>> getAll() {
        List<Testimonial> testimonials = testimonialRepository.findAll().stream()
                .sorted(Comparator.comparing(Testimonial::getDisplayOrder).thenComparing(Testimonial::getCreatedAt).reversed())
                .toList();
        return ResponseEntity.ok(ApiResponse.success(testimonials));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Testimonial>> create(@Valid @RequestBody TestimonialDto dto) {
        Testimonial testimonial = Testimonial.builder()
                .name(dto.getName())
                .role(dto.getRole())
                .text(dto.getText())
                .rating(dto.getRating() == null ? 5 : dto.getRating())
                .avatar(dto.getAvatar())
                .active(dto.getActive() == null || dto.getActive())
                .displayOrder(dto.getDisplayOrder() == null ? 0 : dto.getDisplayOrder())
                .build();
        return ResponseEntity.ok(ApiResponse.success("Created", testimonialRepository.save(testimonial)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Testimonial>> update(@PathVariable Long id, @Valid @RequestBody TestimonialDto dto) {
        Testimonial testimonial = testimonialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Testimonial not found"));
        testimonial.setName(dto.getName());
        testimonial.setRole(dto.getRole());
        testimonial.setText(dto.getText());
        testimonial.setRating(dto.getRating() == null ? 5 : dto.getRating());
        testimonial.setAvatar(dto.getAvatar());
        testimonial.setActive(dto.getActive() == null || dto.getActive());
        testimonial.setDisplayOrder(dto.getDisplayOrder() == null ? 0 : dto.getDisplayOrder());
        return ResponseEntity.ok(ApiResponse.success("Updated", testimonialRepository.save(testimonial)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        testimonialRepository.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success("Deleted", null));
    }
}
