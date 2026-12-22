package com.example.aisupport.dto;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record BookingFine(int percent, BigDecimal sum) {
}
