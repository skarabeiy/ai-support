package com.example.aisupport.service;

import com.example.aisupport.dto.BookingResponse;
import com.example.aisupport.dto.ChatRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingToolService {

    private final ChatClient chatClient;
//    private final BookingTools bookingTools;
    private final ToolCallbackProvider toolCallbackProvider;

    public BookingResponse assistant(ChatRequest request) {

        ChatResponse response = chatClient.prompt()
                .advisors(SessionAdvisors.session(request.sessionId()))
                .system("Ты ассистент сервиса проката «Полка». " +
                        "Для вопросов о конкретных бронях используй инструменты. Не выдумывай данные." +
                        "Не предлагай действий, которых не можешь выполнить" +
                        "Если для вопроса нет подходящего инструмента, скажи, что не можешь на него ответить, и не придумывай ответ.")
                .options(OllamaChatOptions.builder().disableThinking())
                .user(request.message())
                .tools(toolCallbackProvider)
//                .tools(bookingTools)
//                .toolContext(Map.of("userId", request.userId()))
                .call()
                .chatResponse();

        if (response == null || response.getResult() == null) {
            throw new RuntimeException();
        }

        Usage usage = response.getMetadata().getUsage();
        log.info("tokens: prompt={}, completion={}, total={}",
                usage.getPromptTokens(), usage.getCompletionTokens(), usage.getTotalTokens());

        String answer = response.getResult().getOutput().getText();
        return BookingResponse.builder().message(answer).build();
    }
}
