package Phase1_LinearDataStructures;

public class TransactionLinkedList {

    private class Node {
        Transaction data;
        Node next;

        Node(Transaction data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;

    // Insert a transaction at the end
    public void insert(Transaction transaction) {
        Node newNode = new Node(transaction);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;

        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }

    // Display all transactions
    public void display() {
        if (head == null) {
            System.out.println("No transactions available.");
            return;
        }

        Node current = head;

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    // Delete a transaction using its ID
    public boolean delete(String transactionId) {
        if (head == null) {
            return false;
        }

        if (head.data.getTransactionId().equals(transactionId)) {
            head = head.next;
            return true;
        }

        Node current = head;

        while (current.next != null) {
            if (current.next.data.getTransactionId()
                    .equals(transactionId)) {

                current.next = current.next.next;
                return true;
            }

            current = current.next;
        }

        return false;
    }

    // Search for a transaction using its ID
    public Transaction search(String transactionId) {
        Node current = head;

        while (current != null) {
            if (current.data.getTransactionId()
                    .equals(transactionId)) {
                return current.data;
            }

            current = current.next;
        }

        return null;
    }
}
