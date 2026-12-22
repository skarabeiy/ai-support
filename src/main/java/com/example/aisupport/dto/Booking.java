package com.example.aisupport.dto;

import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Builder
public record Booking(
        String id,
        String ownerId,
        String status,
        LocalDateTime startTime,
        BigDecimal price) {
}
