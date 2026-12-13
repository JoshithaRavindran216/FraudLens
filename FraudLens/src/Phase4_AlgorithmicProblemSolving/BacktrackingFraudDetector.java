
package Phase4_AlgorithmicProblemSolving;

public class BacktrackingFraudDetector {

    public static void main(String[] args) {

        int[] transactionAmounts = {1000, 2000, 3000, 4000};
        int targetAmount = 5000;

        System.out.println("=== FRAUDLENS: BACKTRACKING ===");
        System.out.println(
            "Finding transactions totaling: " + targetAmount
        );

        boolean found = findCombination(
            transactionAmounts, targetAmount, 0, 0, ""
        );

        if (!found) {
            System.out.println("No matching combination found.");
        }
    }

    public static boolean findCombination(
            int[] amounts, int target, int index,
            int currentSum, String selected) {

        if (currentSum == target) {
            System.out.println("Matching combination: " + selected);
            return true;
        }

        if (index >= amounts.length || currentSum > target) {
            return false;
        }

        // Include the current transaction
        boolean include = findCombination(
            amounts, target, index + 1,
            currentSum + amounts[index],
            selected + amounts[index] + " "
        );

        // Exclude the current transaction
        boolean exclude = findCombination(
            amounts, target, index + 1,
            currentSum, selected
        );

        return include || exclude;
    }
}
