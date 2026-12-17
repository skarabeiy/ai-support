package com.example.aisupport.service;

import com.example.aisupport.dto.Item;
import com.example.aisupport.dto.ItemLang;
import com.example.aisupport.dto.ItemTopic;
import org.junit.jupiter.api.Test;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.filter.FilterExpressionBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@SpringBootTest
public class VectorDBExperimentTest {

    private static final List<Item> items = List.of(
            Item.builder().text("Как сбросить пароль от аккаунта").lang(ItemLang.RU).topic(ItemTopic.ACCOUNT).build(),
            Item.builder().text("Восстановление доступа к учётной записи").lang(ItemLang.RU).topic(ItemTopic.ACCOUNT).build(),
            Item.builder().text("How can I reset my password").lang(ItemLang.EN).topic(ItemTopic.ACCOUNT).build(),
            Item.builder().text("Товар можно вернуть в течение 14 дней").lang(ItemLang.RU).topic(ItemTopic.RETURNS).build(),
            Item.builder().text("Товар возврату не подлежит").lang(ItemLang.RU).topic(ItemTopic.RETURNS).build(),
            Item.builder().text("Рецепт борща с говядиной").lang(ItemLang.RU).topic(ItemTopic.FOOD).build(),
            Item.builder().text("Как приготовить суп из свёклы").lang(ItemLang.RU).topic(ItemTopic.FOOD).build(),
            Item.builder().text("Расписание электричек до Минска").lang(ItemLang.RU).topic(ItemTopic.TRANSPORT).build()
    );
    private static final String LANG_KEY = "lang";
    private static final String TOPIC_KEY = "topic";

    @Autowired
    private EmbeddingService embeddingService;

//    0,8208  3. How can I reset my password
//0,7697  1. Как сбросить пароль от аккаунта
//0,6905  2. Восстановление доступа к учётной записи
    @Test
    public void experiment() {
        List<Document> documents = items.stream().map(VectorDBExperimentTest::mapToDocument).toList();
        embeddingService.save(documents);

        System.out.println("First experiment");
        String query1 = "забыл пароль";
        System.out.printf("query: %s, topK: 3%n", query1);
        SearchRequest request1 = SearchRequest.builder()
                .query(query1)
                .topK(3)
                .build();

        embeddingService.search(query1, request1);

        System.out.println("Second experiment");
        System.out.printf("query: %s, topK: 3, lang: ru %n", query1);
        SearchRequest request2 = SearchRequest.builder()
                .query(query1)
                .topK(3)
                .filterExpression(new FilterExpressionBuilder().eq(LANG_KEY, ItemLang.RU).build())
                .build();

        embeddingService.search(query1, request2);

        System.out.println("Third experiment");
        String query2 = "что приготовить на ужин";
        System.out.printf("query: %s, topK: 3, similarityThreshold = 0.7, 0.5 и 0.3 %n", query2);
        SearchRequest request3 = SearchRequest.builder()
                .query(query2)
                .topK(3)
                .similarityThreshold(0.7)
                .build();
        SearchRequest request4 = SearchRequest.builder()
                .query(query2)
                .topK(3)
                .similarityThreshold(0.5)
                .build();
        SearchRequest request5 = SearchRequest.builder()
                .query(query2)
                .topK(3)
                .similarityThreshold(0.3)
                .build();
        embeddingService.search(query2, request3);
        embeddingService.search(query2, request4);
        embeddingService.search(query2, request5);
    }

    private static String getRandomUUIDFromString(String s) {
        return UUID.nameUUIDFromBytes(s.getBytes(StandardCharsets.UTF_8)).toString();
    }

    private static Document mapToDocument(Item item) {
        return Document.builder()
                .id(getRandomUUIDFromString(item.text()))
                .text(item.text())
                .metadata(Map.of(LANG_KEY, item.lang(), TOPIC_KEY, item.topic()))
                .build();
    }
}
