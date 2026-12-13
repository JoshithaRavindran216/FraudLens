
package Phase4_AlgorithmicProblemSolving;

import java.util.Arrays;
import java.util.Comparator;

public class GreedyFraudDetector {

    public static void main(String[] args) {

        String[] transactionIds = {
            "T101", "T102", "T103", "T104", "T105"
        };

        int[] riskScores = {
            40, 95, 70, 30, 85
        };

        int investigationLimit = 3;

        Integer[] indices = new Integer[transactionIds.length];

        for (int i = 0; i < indices.length; i++) {
            indices[i] = i;
        }

        Arrays.sort(indices, Comparator.comparingInt(
            (Integer i) -> riskScores[i]
        ).reversed());

        System.out.println("=== FRAUDLENS: GREEDY ALGORITHM ===");
        System.out.println("Transactions selected for investigation:");

        for (int i = 0; i < investigationLimit; i++) {
            int index = indices[i];

            System.out.println(
                transactionIds[index]
                + " | Risk Score: " + riskScores[index]
            );
        }
    }
}
