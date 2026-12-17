package com.example.aisupport.service;

import com.example.aisupport.dto.DocumentChunk;
import com.example.aisupport.dto.EmbeddedChunk;
import com.example.aisupport.utils.ChunkingUtilsOld;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmbeddingServiceOld {

    private static final int CHUNK_SIZE = 500;
    private static final int OVERLAP = 50;
    private static final int BATCH_SIZE = 50;

    private final EmbeddingModel embeddingModel;

    public List<EmbeddedChunk> embed(String text) {

        List<DocumentChunk> chunks = ChunkingUtilsOld.split(text, CHUNK_SIZE, OVERLAP);

        return embedInBatches(chunks, BATCH_SIZE);
    }

    private List<EmbeddedChunk> embedInBatches(List<DocumentChunk> chunks, int batchSize) {

        if (batchSize <= 0) {
            throw new IllegalArgumentException("Batch size must be greater than 0");
        }

        if (chunks.isEmpty()) {
            return List.of();
        }

        List<EmbeddedChunk> res = new ArrayList<>(chunks.size());

        for (int start = 0; start < chunks.size(); start += batchSize) {

            int end = start + Math.min(batchSize, chunks.size() - start);

            List<DocumentChunk> batch = chunks.subList(start, end);

            List<float[]> embeddings = embeddingModel.embed(batch.stream().map(DocumentChunk::content).toList());

            if (embeddings.size() != batch.size()) {
                throw new IllegalStateException("Embedding count does not match batch size");
            }

            for (int i = 0; i < embeddings.size(); i++) {
                res.add(EmbeddedChunk.builder()
                                .chunk(batch.get(i))
                                .embedding(embeddings.get(i))
                        .build());
            }
        }

        return res;
    }
}
