package com.example.aisupport.dto;

import lombok.Builder;

@Builder
public record AssistantResponse(String message, Route route) {
}
