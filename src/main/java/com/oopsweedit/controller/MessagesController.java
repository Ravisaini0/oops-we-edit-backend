package com.oopsweedit.controller;

import com.oopsweedit.dto.ApiResponse;
import com.oopsweedit.dto.MessageDto;
import com.oopsweedit.entity.Message;
import com.oopsweedit.repository.MessageRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
public class MessagesController {

    private final MessageRepository messageRepository;

    @PostMapping
    public ResponseEntity<ApiResponse<Message>> sendMessage(@Valid @RequestBody MessageDto dto) {
        Message message = Message.builder()
                .senderName(dto.getName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .service(dto.getService())
                .message(dto.getMessage())
                .read(false)
                .build();
        Message saved = messageRepository.save(message);
        return ResponseEntity.ok(ApiResponse.success("Message sent successfully", saved));
    }
}
