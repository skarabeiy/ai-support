package com.example.aisupport.service;

import com.example.aisupport.dto.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AssistantService {

    private final RouterService routerService;
    private final RagService ragService;
    private final BookingToolService bookingToolService;

    public AssistantResponse handle(ChatRequest chatRequest) {

        RouteDecision routeDecision = routerService.classify(chatRequest.sessionId(), chatRequest.message());

        AssistantResponse assistantResponse;

        if (routeDecision.route() == Route.FAQ) {
            RagResponse ragResponse = ragService.answer(chatRequest);
            assistantResponse = AssistantResponse.builder()
                    .message(ragResponse.answer())
                    .route(Route.FAQ)
                    .build();

        } else if (routeDecision.route() == Route.BOOKING) {
            BookingResponse bookingResponse = bookingToolService.assistant(chatRequest);
            assistantResponse = AssistantResponse.builder()
                    .message(bookingResponse.message())
                    .route(Route.BOOKING)
                    .build();

        } else {
            assistantResponse = AssistantResponse.builder()
                    .message("Асисстент отвечает только на вопросы о сервисе Полка")
                    .route(Route.OTHER)
                    .build();
        }

        return assistantResponse;
    }
}
