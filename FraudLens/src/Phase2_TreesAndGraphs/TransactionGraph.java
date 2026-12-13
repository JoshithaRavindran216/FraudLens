
package Phase2_TreesAndGraphs;

import java.util.*;

public class TransactionGraph {

    private final Map<String, List<String>> graph;

    public TransactionGraph() {
        graph = new HashMap<>();
    }

    // Add an account as a vertex
    public void addAccount(String account) {
        graph.putIfAbsent(account, new ArrayList<>());
    }

    // Add a transaction as an edge between accounts
    public void addTransaction(String from, String to) {
        addAccount(from);
        addAccount(to);

        graph.get(from).add(to);
    }

    // Display all account connections
    public void displayGraph() {
        System.out.println("Transaction Graph:");

        for (String account : graph.keySet()) {
            System.out.println(account + " -> " + graph.get(account));
        }
    }

    // Search for a path between two accounts using BFS
    public boolean hasPath(String start, String destination) {
        if (!graph.containsKey(start) || !graph.containsKey(destination)) {
            return false;
        }

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();

            if (current.equals(destination)) {
                return true;
            }

            for (String neighbour : graph.get(current)) {
                if (!visited.contains(neighbour)) {
                    visited.add(neighbour);
                    queue.add(neighbour);
                }
            }
        }

        return false;
    }
}
