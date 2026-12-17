package com.example.aisupport.service;

import com.example.aisupport.utils.VectorUtils;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class EmbeddingExperimentTest {

    private static final List<String> SENTENCES = List.of(
            "Как сбросить пароль от аккаунта",
            "Восстановление доступа к учётной записи",
            "How can I reset my password",
            "Товар можно вернуть в течение 14 дней",
            "Товар возврату не подлежит",
            "Рецепт борща с говядиной",
            "Как приготовить суп из свёклы",
            "Расписание электричек до Минска"
    );

    private static final List<String> QUERIES = List.of(
            "забыл пароль",
            "можно ли вернуть покупку",
            "что приготовить на ужин"
    );

    @Autowired
    private EmbeddingService embeddingService;

    @Test
    void embeddingsExperiment() {
        List<float[]> docVectors = SENTENCES.stream()
                .map(embeddingService::embed)
                .toList();

        int dimension = docVectors.getFirst().length;
        System.out.println("=== Размерность: " + dimension);
        assertEquals(1024, dimension); // у bge-m3 должно быть 1024

        System.out.println("\n=== Длины векторов");
        for (int i = 0; i < docVectors.size(); i++) {
            System.out.printf("%d. %.4f  %s%n",
                    i + 1, VectorUtils.length(docVectors.get(i)), SENTENCES.get(i));
        }

        for (String query : QUERIES) {
            float[] queryVector = embeddingService.embed(query);

            System.out.println("\n=== Запрос: \"" + query + "\"");
            IntStream.range(0, SENTENCES.size())
                    .boxed()
                    .sorted(Comparator.comparingDouble(
                            (Integer i) -> VectorUtils.cosineSimilarity(queryVector, docVectors.get(i))
                    ).reversed())
                    .forEach(i -> System.out.printf("%.4f  %d. %s%n",
                            VectorUtils.cosineSimilarity(queryVector, docVectors.get(i)),
                            i + 1,
                            SENTENCES.get(i)));
        }
    }
}
