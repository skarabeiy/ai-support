package com.example.aisupport.dto;

import lombok.Builder;

@Builder
public record ChatRequest(String sessionId, String message, String userId) {
}
