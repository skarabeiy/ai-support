package com.example.aisupport.service;

import com.example.aisupport.dto.ChatRequest;
import com.example.aisupport.dto.RagResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.document.Document;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class RagService {

    private final PdfService pdfService;
    private final EmbeddingService embeddingService;
    private final ChatClient chatClient;
    private final VectorStore vectorStore;

    private static final TokenTextSplitter SPLITTER = TokenTextSplitter.builder()
            .withChunkSize(800)
            .withChunkOverlap(100)
            .withMinChunkSizeChars(350)
            .withMinChunkLengthToEmbed(5)
            .withMaxNumChunks(10000)
            .withKeepSeparator(true)
            .build();
    private static final String SYSTEM_PROMPT = """
        Ты отвечаешь на вопросы о сервисе проката «Полка».
        Отвечай только по контексту ниже. Если ответа в нём нет, так и скажи.

        Контекст:
        {context}
        """;

    public RagResponse answer(ChatRequest request) {

        QuestionAnswerAdvisor qaAdvisor = QuestionAnswerAdvisor.builder(vectorStore)
                .searchRequest(SearchRequest.builder()
                        .topK(3)
                        .similarityThreshold(0.5)
                        .build())
                .build();

        String answer = chatClient.prompt()
                .advisors(qaAdvisor)
                .advisors(SessionAdvisors.session(request.sessionId()))
                .options(OllamaChatOptions.builder().disableThinking())
                .user(request.message())
                .call()
                .content();
        return RagResponse.builder().answer(answer).build();
    }

    public void save() {
        List<Document> documents = pdfService.read();

        documents.forEach(doc -> doc.getMetadata().putAll(Map.of(
                "source", "FAQService.pdf",
                "lang", "RU",
                "embeddingModel", "bge-m3"
        )));

        List<Document> chunks = SPLITTER.apply(documents);
        embeddingService.save(chunks);
    }
}
