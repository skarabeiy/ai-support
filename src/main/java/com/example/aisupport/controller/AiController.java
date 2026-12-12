package com.example.aisupport.controller;

import com.example.aisupport.dto.AiResponse;
import com.example.aisupport.dto.ChatRequest;
import com.example.aisupport.service.AiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/chat")
    public ResponseEntity<AiResponse> chat(@RequestBody ChatRequest request) {
        AiResponse answer = aiService.ask(request);

        return ResponseEntity.ok(answer);
    }
}