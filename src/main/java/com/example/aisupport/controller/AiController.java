package com.example.aisupport.controller;

import com.example.aisupport.dto.AiResponse;
import com.example.aisupport.dto.BookingResponse;
import com.example.aisupport.dto.ChatRequest;
import com.example.aisupport.dto.RagResponse;
import com.example.aisupport.service.AiService;
import com.example.aisupport.service.BookingToolService;
import com.example.aisupport.service.RagService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AiController {

    private final AiService aiService;
    private final RagService ragService;
    private final BookingToolService bookingToolService;

    @PostMapping("/chat")
    public ResponseEntity<AiResponse> chat(@RequestBody ChatRequest request) {
        AiResponse answer = aiService.ask(request);

        return ResponseEntity.ok(answer);
    }

    @PostMapping("/rag/answer")
    public ResponseEntity<RagResponse> answer(@RequestBody ChatRequest request) {

        return ResponseEntity.ok(ragService.answer(request));
    }

    @PostMapping("/assistant")
    public ResponseEntity<BookingResponse> assistant(@RequestBody ChatRequest request) {

        return ResponseEntity.ok(bookingToolService.assistant(request));
    }
}