package com.example.aisupport.controller;

import com.example.aisupport.dto.*;
import com.example.aisupport.service.AiService;
import com.example.aisupport.service.AssistantService;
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
    private final AssistantService assistantService;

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

    @PostMapping("/assistant/route")
    public ResponseEntity<AssistantResponse> assistantRoute(@RequestBody ChatRequest request) {

        return ResponseEntity.ok(assistantService.handle(request));
    }
}