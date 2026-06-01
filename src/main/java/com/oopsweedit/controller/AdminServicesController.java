package com.oopsweedit.controller;

import com.oopsweedit.dto.ApiResponse;
import com.oopsweedit.dto.ServiceDto;
import com.oopsweedit.entity.Service;
import com.oopsweedit.repository.ServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/services")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class AdminServicesController {

    private final ServiceRepository serviceRepository;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Service>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(serviceRepository.findAll()));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Service>> create(@RequestBody ServiceDto dto) {
        Service service = Service.builder()
                .icon(dto.getIcon())
                .title(dto.getTitle())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .color(dto.getColor())
                .displayOrder(dto.getDisplayOrder() != null ? dto.getDisplayOrder() : 0)
                .active(dto.getActive() != null ? dto.getActive() : true)
                .build();
        return ResponseEntity.ok(ApiResponse.success("Created", serviceRepository.save(service)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Service>> update(@PathVariable Long id, @RequestBody ServiceDto dto) {
        Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service not found"));

        if (dto.getIcon() != null) service.setIcon(dto.getIcon());
        if (dto.getTitle() != null) service.setTitle(dto.getTitle());
        if (dto.getDescription() != null) service.setDescription(dto.getDescription());
        if (dto.getPrice() != null) service.setPrice(dto.getPrice());
        if (dto.getColor() != null) service.setColor(dto.getColor());
        if (dto.getActive() != null) service.setActive(dto.getActive());
        if (dto.getDisplayOrder() != null) service.setDisplayOrder(dto.getDisplayOrder());

        return ResponseEntity.ok(ApiResponse.success("Updated", serviceRepository.save(service)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        serviceRepository.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success("Deleted", null));
    }
}
