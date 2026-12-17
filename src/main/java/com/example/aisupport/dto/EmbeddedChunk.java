package com.example.aisupport.dto;

import lombok.Builder;

@Builder
public record EmbeddedChunk(DocumentChunk chunk, float[] embedding) {
}
