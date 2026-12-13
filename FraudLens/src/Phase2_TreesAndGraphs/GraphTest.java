
package Phase2_TreesAndGraphs;

public class GraphTest {

    public static void main(String[] args) {

        TransactionGraph graph = new TransactionGraph();

        // Add sample transactions
        graph.addTransaction("ACC01", "ACC02");
        graph.addTransaction("ACC02", "ACC03");
        graph.addTransaction("ACC04", "ACC02");
        graph.addTransaction("ACC03", "ACC05");

        // Display the graph
        graph.displayGraph();

        // Test path searching
        System.out.println("\nChecking transaction paths:");

        System.out.println(
            "ACC01 to ACC03: " +
            graph.hasPath("ACC01", "ACC03")
        );

        System.out.println(
            "ACC04 to ACC05: " +
            graph.hasPath("ACC04", "ACC05")
        );

        System.out.println(
            "ACC05 to ACC01: " +
            graph.hasPath("ACC05", "ACC01")
        );
    }
}
