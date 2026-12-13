
package Phase3_SearchingAndSorting;

import java.util.Arrays;

public class SearchingSortingTest {

    public static void main(String[] args) {

        String[] transactionIds = {
            "T103", "T101", "T105", "T102", "T104"
        };

        double[] transactionAmounts = {
            9000, 5000, 30000, 25000, 7000
        };

        System.out.println("=== FRAUDLENS PHASE 3 ===");

        // Display original transaction IDs
        System.out.println("\nOriginal Transaction IDs:");
        System.out.println(Arrays.toString(transactionIds));

        // Linear Search
        String target = "T102";

        int linearResult =
            TransactionSearch.linearSearch(transactionIds, target);

        System.out.println("\nLinear Search for " + target + ": "
            + (linearResult != -1 ? "Found at index " + linearResult
                                  : "Not found"));

        // Sort transaction IDs using Merge Sort
        TransactionSort.mergeSort(transactionIds);

        System.out.println("\nTransaction IDs after Merge Sort:");
        System.out.println(Arrays.toString(transactionIds));

        // Binary Search on sorted IDs
        int binaryResult =
            TransactionSearch.binarySearch(transactionIds, target);

        System.out.println("\nBinary Search for " + target + ": "
            + (binaryResult != -1 ? "Found at index " + binaryResult
                                  : "Not found"));

        // Sort transaction amounts using Merge Sort
        TransactionSort.mergeSort(transactionAmounts);

        System.out.println("\nTransaction Amounts in Ascending Order:");
        System.out.println(Arrays.toString(transactionAmounts));

        // Identify amounts above a simple review threshold
        double threshold = 20000;

        System.out.println("\nTransactions requiring amount review (above "
            + threshold + "):");

        for (double amount : transactionAmounts) {
            if (amount > threshold) {
                System.out.println("Amount: " + amount);
            }
        }

        System.out.println("\nPhase 3 completed successfully.");
    }
}
