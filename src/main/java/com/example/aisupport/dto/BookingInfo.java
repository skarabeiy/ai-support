package com.example.aisupport.dto;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record BookingInfo(String status, LocalDateTime startTime) {
}
