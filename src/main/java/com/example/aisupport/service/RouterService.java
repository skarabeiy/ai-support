package com.example.aisupport.service;

import com.example.aisupport.dto.Route;
import com.example.aisupport.dto.RouteDecision;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.AdvisorParams;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class RouterService {

    private static final String ROUTER_PROMPT = """
            /no_think
            Ты классификатор запросов для сервиса проката вещей «Полка».
            Твоя единственная задача: определить категорию вопроса пользователя.
            Не отвечай на сам вопрос.
            
            Категории:
            - FAQ: общие правила и условия сервиса, не привязанные к конкретной брони: \
            регистрация и аккаунт, сроки аренды, бронирование заранее, продление, \
            возвраты и отмены в общем, постаматы.
            - BOOKING: вопрос о конкретной брони пользователя: статус, время начала, \
            расчёт штрафа или суммы по определённой брони. Обычно содержит номер вида B-123 \
            или слова «моя бронь».
            - OTHER: всё остальное, что не относится к сервису «Полка».
            
            Правила:
            - Если номера брони нет и вопрос про общие условия, это FAQ.
            - Если вопрос про «мою бронь» (статус, время), это BOOKING, даже без номера.
            
            Примеры:
            Вопрос: Нужен ли паспорт для регистрации? -> FAQ
            Вопрос: Сколько вещей можно взять одновременно? -> FAQ
            Вопрос: Что с моей бронью B-205, она ещё активна? -> BOOKING
            Вопрос: Во сколько начинается бронь B-310? -> BOOKING
            Вопрос: Какая завтра погода? -> OTHER
            Вопрос: Напиши стихотворение про осень -> OTHER
            
            Верни только категорию.
            """;

    private final ChatClient chatClient;

    public RouteDecision classify(String sessionId, String message) {
        RouteDecision routeDecision;
        try {
            routeDecision = chatClient.prompt()
                    .advisors(AdvisorParams.ENABLE_NATIVE_STRUCTURED_OUTPUT)
                    .advisors(SessionAdvisors.session(sessionId))
                    .options(OllamaChatOptions.builder().temperature(0.0).disableThinking())
                    .system(ROUTER_PROMPT)
                    .user(message)
                    .call()
                    .entity(RouteDecision.class);
        } catch (Exception e) {
            log.error(e.getMessage());
            return RouteDecision.builder().route(Route.OTHER).build();
        }

        if (routeDecision == null) {
            return RouteDecision.builder().route(Route.OTHER).build();
        }

        log.info("Router decision: {}, time: {}", routeDecision.route(), LocalDateTime.now());

        return routeDecision;
    }
}
