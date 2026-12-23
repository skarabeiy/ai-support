package com.example.aisupport.service;

import com.example.aisupport.dto.AiResponse;
import com.example.aisupport.dto.ChatRequest;
import org.springframework.ai.chat.client.AdvisorParams;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.stereotype.Service;

@Service
public class AiService {

    private static final String SYSTEM_PROMPT = """
            1. Отвечай на русском языке.
            2. Объясняй технические концепции с примерами Java.
            3. Если вопрос не относится к программированию, вежливо сообщи об этом.
            4. Не придумывай несуществующие Java API.
            5. Поле confidence должно содержать только одно из значений:
               HIGH, MEDIUM или LOW.
               HIGH — хорошо уверен в ответе.
               MEDIUM — есть некоторая неопределённость.
               LOW — недостаточно информации для уверенного ответа.
            """;

    private final ChatClient chatClient;

    public AiService(ChatClient  chatClient) {
        this.chatClient = chatClient;
    }

    public AiResponse ask(ChatRequest request) {

        return chatClient.prompt()
                .advisors(AdvisorParams.ENABLE_NATIVE_STRUCTURED_OUTPUT)
                .advisors(SessionAdvisors.session(request.sessionId()))
                .options(OllamaChatOptions.builder().disableThinking())
                .system(SYSTEM_PROMPT)
                .user(request.message())
                .call()
                .entity(AiResponse.class);
    }
}