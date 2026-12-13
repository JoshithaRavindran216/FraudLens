package Phase1_LinearDataStructures;

public class QueueUsingLinkedList {

    private class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;

    public void enqueue(String transactionId) {
        Node newNode = new Node(transactionId);

        if (rear == null) {
            front = rear = newNode;
            return;
        }

        rear.next = newNode;
        rear = newNode;
    }

    public String dequeue() {
        if (front == null) {
            return null;
        }

        String transactionId = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return transactionId;
    }

    public void display() {
        Node current = front;

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
