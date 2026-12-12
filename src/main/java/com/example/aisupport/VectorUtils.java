package com.example.aisupport;

import java.util.List;

public class VectorUtils {

    public static double cosineSimilarity(
            List<Double> vectorA,
            List<Double> vectorB
    ) {

        if (vectorA.size() != vectorB.size()) {
            return 0;
        }

        double vectorALength = Math.sqrt(vectorA.stream().mapToDouble(d -> d * d).sum());
        if (vectorALength == 0) {
            return 0;
        }

        double vectorBLength = Math.sqrt(vectorB.stream().mapToDouble(d -> d * d).sum());
        if (vectorBLength == 0) {
            return 0;
        }

        double scalarProduct = 0.0;
        for (int i = 0; i < vectorA.size(); i++) {
            scalarProduct = scalarProduct + vectorA.get(i) * vectorB.get(i);
        }

        return scalarProduct / (vectorALength * vectorBLength);
    }
}
