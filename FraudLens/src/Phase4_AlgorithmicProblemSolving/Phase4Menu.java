
package Phase4_AlgorithmicProblemSolving;

import java.util.Scanner;

public class Phase4Menu {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            run(scanner);
        }
    }

    // Uses the Scanner provided by the calling application
    public static void run(Scanner scanner) {

        int choice;

        do {
            System.out.println("\n===== FRAUDLENS PHASE 4 =====");
            System.out.println("1. Greedy Algorithm");
            System.out.println("2. Dynamic Programming");
            System.out.println("3. Backtracking");
            System.out.println("4. Return to Main Menu");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1 ->
                    GreedyFraudDetector.main(new String[0]);

                case 2 ->
                    DynamicProgrammingFraudDetector.main(new String[0]);

                case 3 ->
                    BacktrackingFraudDetector.main(new String[0]);

                case 4 ->
                    System.out.println("Returning to Main Menu.");

                default ->
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 4);
    }
}
