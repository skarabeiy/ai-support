package com.example.aisupport.service;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmbeddingService {

    private final EmbeddingModel embeddingModel;
    private final VectorStore vectorStore;

    public float[] embed(String text) {
        return embeddingModel.embed(text);
    }

    public void save(List<Document> documents) {
        if (documents == null || documents.isEmpty()) {
            return;
        }
        vectorStore.add(documents);
    }

    public List<Document> search(SearchRequest request) {
        return vectorStore.similaritySearch(request);
    }

    public void search(String title, SearchRequest request) {
        System.out.println("\n=== " + title);
        List<Document> results = vectorStore.similaritySearch(request);
        if (results.isEmpty()) {
            System.out.println("(пусто)");
            return;
        }
        for (Document d : results) {
            System.out.printf("%.4f  %s  %s%n", d.getScore(), d.getMetadata(), d.getText());
        }
    }
}
