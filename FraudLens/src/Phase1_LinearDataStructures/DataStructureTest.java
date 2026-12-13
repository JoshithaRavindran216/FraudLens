package Phase1_LinearDataStructures;

public class DataStructureTest {

    public static void main(String[] args) {

        StackUsingLinkedList stack =
                new StackUsingLinkedList();

        stack.push("T101 flagged for review");
        stack.push("T102 flagged for review");
        stack.push("T103 flagged for review");

        System.out.println("=== STACK TEST ===");
        stack.display();

        System.out.println("Popped: " + stack.pop());

        QueueUsingLinkedList queue =
                new QueueUsingLinkedList();

        queue.enqueue("T101");
        queue.enqueue("T102");
        queue.enqueue("T103");

        System.out.println("\n=== QUEUE TEST ===");
        queue.display();

        System.out.println("Dequeued: " + queue.dequeue());
    }
}
