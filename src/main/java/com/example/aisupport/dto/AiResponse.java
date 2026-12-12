package com.example.aisupport.dto;

import java.util.List;

public record AiResponse(
        String answer,
        Confidence confidence,
        List<String> relatedTopics
) {
    public enum Confidence {
        HIGH,
        MEDIUM,
        LOW
    }
}