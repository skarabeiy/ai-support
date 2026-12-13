package com.example.aisupport.service;

import com.example.aisupport.dto.DocumentChunk;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChunkingService {

    public List<DocumentChunk> split(String text, int chunkSize, int overlap) {
        validate(text, chunkSize, overlap);

        if (text.isEmpty()) {
            return List.of();
        }

        List<DocumentChunk> chunks = new ArrayList<>();
        int step = chunkSize - overlap;

        int chunkIndex = 0;
        for (int start = 0; start < text.length(); start += step) {
            int end = Math.min(start + chunkSize, text.length());
            chunks.add(DocumentChunk.builder()
                            .content(text.substring(start, end))
                            .chunkIndex(chunkIndex)
                            .startOffset(start)
                            .endOffset(end)
                    .build());

            chunkIndex++;
            if (end == text.length()) {
                break;
            }
        }

        return chunks;
    }

    private static void validate(String text, int chunkSize, int overlap){
        if (text == null) {
            throw new IllegalArgumentException("Text is null!");
        }

        if (chunkSize <= 0) {
            throw new IllegalArgumentException("Invalid chunkSize!");
        }

        if (overlap < 0) {
            throw new IllegalArgumentException("Invalid overlap!");
        }

        if (overlap >= chunkSize) {
            throw new IllegalArgumentException("Overlap can't be greater or equals to chunkSize!");
        }
    }
}
