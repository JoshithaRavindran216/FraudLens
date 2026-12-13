import Phase1_LinearDataStructures.DataStructureTest;
import Phase1_LinearDataStructures.Transaction;
import Phase1_LinearDataStructures.TransactionLinkedList;
import Phase2_TreesAndGraphs.BSTTest;
import Phase2_TreesAndGraphs.GraphTest;
import Phase2_TreesAndGraphs.TreeTest;
import Phase3_SearchingAndSorting.SearchingSortingTest;
import Phase4_AlgorithmicProblemSolving.Phase4Menu;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.util.Arrays;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;

public class Main {

    public static void main(String[] args) {
        if (!showLogin()) {
            System.out.println("Login cancelled.");
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            int choice;

            do {
                System.out.println("\n========== FRAUDLENS ==========");
                System.out.println("1. Phase 1 - Linear Data Structures");
                System.out.println("2. Phase 2 - Trees and Graphs");
                System.out.println("3. Phase 3 - Searching and Sorting");
                System.out.println("4. Phase 4 - Algorithmic Problem Solving");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                choice = scanner.nextInt();

                switch (choice) {
                    case 1 -> runPhase1();
                    case 2 -> {
                        System.out.println("\n=== FRAUDLENS: PHASE 2 ===");
                        System.out.println("\n--- Binary Tree ---");
                        TreeTest.main(new String[0]);

                        System.out.println("\n--- Binary Search Tree ---");
                        BSTTest.main(new String[0]);

                        System.out.println("\n--- Transaction Graph ---");
                        GraphTest.main(new String[0]);
                    }
                    case 3 -> SearchingSortingTest.main(new String[0]);
                    case 4 -> Phase4Menu.run(scanner);
                    case 5 -> System.out.println("Exiting FraudLens.");
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            } while (choice != 5);
        }
    }

    private static boolean showLogin() {
        AtomicBoolean authenticated = new AtomicBoolean(false);

        Runnable createLoginWindow = () -> {
            JDialog dialog = new JDialog((Frame) null, "FraudLens | Sign in", true);
            dialog.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

            JPanel root = new JPanel(new BorderLayout());
            root.setBackground(new Color(245, 248, 252));

            JPanel header = new JPanel();
            header.setBackground(new Color(20, 42, 70));
            header.setBorder(BorderFactory.createEmptyBorder(26, 30, 24, 30));
            header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

            JLabel title = new JLabel("FraudLens");
            title.setForeground(Color.WHITE);
            title.setFont(new Font("SansSerif", Font.BOLD, 28));

            JLabel subtitle = new JLabel("Secure sign-in to your account");
            subtitle.setForeground(new Color(215, 226, 238));
            subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));

            header.add(title);
            header.add(Box.createVerticalStrut(6));
            header.add(subtitle);
            root.add(header, BorderLayout.NORTH);

            JPanel form = new JPanel();
            form.setOpaque(false);
            form.setBorder(BorderFactory.createEmptyBorder(26, 30, 24, 30));
            form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));

            JTextField usernameField = new JTextField();
            JPasswordField passwordField = new JPasswordField();
            styleLoginField(usernameField);
            styleLoginField(passwordField);

            addLoginField(form, "Username", usernameField);
            form.add(Box.createVerticalStrut(16));
            addLoginField(form, "Password", passwordField);
            form.add(Box.createVerticalStrut(10));

            JLabel error = new JLabel(" ");
            error.setForeground(new Color(190, 45, 45));
            error.setFont(new Font("SansSerif", Font.PLAIN, 12));
            error.setAlignmentX(JComponent.LEFT_ALIGNMENT);
            form.add(error);

            JButton loginButton = new JButton("Sign in");
            loginButton.setBackground(new Color(37, 99, 235));
            loginButton.setForeground(Color.WHITE);
            loginButton.setOpaque(true);
            loginButton.setFocusPainted(false);
            loginButton.setFont(new Font("SansSerif", Font.BOLD, 14));
            loginButton.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
            loginButton.setAlignmentX(JComponent.LEFT_ALIGNMENT);
            loginButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
            form.add(Box.createVerticalStrut(8));
            form.add(loginButton);

            JLabel demo = new JLabel("Demo login: demo / fraudlens123");
            demo.setForeground(new Color(95, 108, 125));
            demo.setFont(new Font("SansSerif", Font.PLAIN, 12));
            demo.setAlignmentX(JComponent.LEFT_ALIGNMENT);
            demo.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
            form.add(demo);

            Runnable authenticate = () -> {
                char[] password = passwordField.getPassword();
                boolean valid = usernameField.getText().trim().equals("demo")
                    && Arrays.equals(password, "fraudlens123".toCharArray());
                Arrays.fill(password, '\0');

                if (valid) {
                    authenticated.set(true);
                    dialog.dispose();
                } else {
                    error.setText("Incorrect username or password.");
                    passwordField.setText("");
                    passwordField.requestFocusInWindow();
                }
            };

            loginButton.addActionListener(event -> authenticate.run());
            passwordField.addActionListener(event -> authenticate.run());
            dialog.getRootPane().setDefaultButton(loginButton);

            root.add(form, BorderLayout.CENTER);
            dialog.setContentPane(root);
            dialog.setSize(430, 420);
            dialog.setResizable(false);
            dialog.setLocationRelativeTo(null);
            dialog.setVisible(true);
        };

        try {
            if (SwingUtilities.isEventDispatchThread()) {
                createLoginWindow.run();
            } else {
                SwingUtilities.invokeAndWait(createLoginWindow);
            }
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            System.err.println("Login window was interrupted.");
            return false;
        } catch (Exception exception) {
            System.err.println("Could not open the login window: " + exception.getMessage());
            return false;
        }

        return authenticated.get();
    }

    private static void addLoginField(JPanel form, String labelText, JComponent field) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        label.setForeground(new Color(45, 57, 72));
        label.setAlignmentX(JComponent.LEFT_ALIGNMENT);
        form.add(label);
        form.add(Box.createVerticalStrut(6));
        form.add(field);
    }

    private static void styleLoginField(JTextField field) {
        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(205, 214, 225)),
            BorderFactory.createEmptyBorder(9, 10, 9, 10)
        ));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        field.setAlignmentX(JComponent.LEFT_ALIGNMENT);
    }

    private static void runPhase1() {
        TransactionLinkedList transactions = new TransactionLinkedList();

        transactions.insert(new Transaction("T101", "ACC01", "ACC02", 5000));
        transactions.insert(new Transaction("T102", "ACC02", "ACC03", 25000));
        transactions.insert(new Transaction("T103", "ACC04", "ACC02", 9000));

        System.out.println("\n=== FRAUDLENS: PHASE 1 ===");
        System.out.println("\n--- Linked List Test ---");
        System.out.println("All Transactions:");
        transactions.display();

        System.out.println("\nSearching for T102:");
        Transaction result = transactions.search("T102");

        if (result != null) {
            System.out.println(result);
        } else {
            System.out.println("Transaction not found.");
        }

        System.out.println("\nDeleting T101:");
        boolean deleted = transactions.delete("T101");

        if (deleted) {
            System.out.println("Transaction deleted.");
        } else {
            System.out.println("Transaction not found.");
        }

        System.out.println("\nTransactions after deletion:");
        transactions.display();

        System.out.println("\n--- Stack and Queue Test ---");
        DataStructureTest.main(new String[0]);

        System.out.println("\nPhase 1 completed successfully.");
    }
}