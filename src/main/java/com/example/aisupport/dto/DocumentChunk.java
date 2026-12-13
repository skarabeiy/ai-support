package com.example.aisupport.dto;

import lombok.Builder;

@Builder
public record DocumentChunk(
        String content,
        int chunkIndex,
        int startOffset,
        int endOffset
) {}
