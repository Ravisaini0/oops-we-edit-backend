package com.oopsweedit.controller;

import com.oopsweedit.dto.ApiResponse;
import com.oopsweedit.entity.Message;
import com.oopsweedit.repository.MessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/messages")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class AdminMessagesController {

    private final MessageRepository messageRepository;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Message>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(messageRepository.findAllByOrderByCreatedAtDesc()));
    }

    @PutMapping("/{id}/read")
    public ResponseEntity<ApiResponse<Message>> markRead(@PathVariable Long id) {
        Message msg = messageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message not found"));
        msg.setRead(true);
        return ResponseEntity.ok(ApiResponse.success("Marked as read", messageRepository.save(msg)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        messageRepository.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success("Deleted", null));
    }
}
