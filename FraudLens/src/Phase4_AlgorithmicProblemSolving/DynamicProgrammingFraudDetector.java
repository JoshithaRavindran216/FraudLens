
package Phase4_AlgorithmicProblemSolving;

public class DynamicProgrammingFraudDetector {

    public static void main(String[] args) {

        // Potential fraud value of each transaction
        int[] fraudValues = {60, 100, 120};

        // Investigation resources required for each transaction
        int[] costs = {1, 2, 3};

        // Total investigation capacity available
        int capacity = 3;

        int n = fraudValues.length;

        // dp[i][w] stores the maximum value using
        // the first i transactions within capacity w
        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {

                if (costs[i - 1] <= w) {

                    dp[i][w] = Math.max(
                        fraudValues[i - 1]
                            + dp[i - 1][w - costs[i - 1]],
                        dp[i - 1][w]
                    );

                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        System.out.println(
            "=== FRAUDLENS: DYNAMIC PROGRAMMING ==="
        );

        System.out.println(
            "Maximum fraud value that can be investigated: "
            + dp[n][capacity]
        );

        System.out.println("Selected transactions:");

        int w = capacity;

        for (int i = n; i > 0; i--) {

            if (dp[i][w] != dp[i - 1][w]) {
                System.out.println(
                    "Transaction " + i
                    + " | Fraud Value: " + fraudValues[i - 1]
                    + " | Cost: " + costs[i - 1]
                );

                w = w - costs[i - 1];
            }
        }
    }
}
