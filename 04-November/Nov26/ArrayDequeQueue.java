import java.util.ArrayDeque;
import java.util.Queue;
public class ArrayDequeQueue {
    public static void main(String[] args) {
        // Use ArrayDeque through the Queue interface
        Queue<String> customers = new ArrayDeque<>();
        // Add customers to the end of the queue
        customers.offer("Amar");
        customers.offer("Rahul");
        customers.offer("Priya");
        customers.offer("Kiran");
        System.out.println("Queue: " + customers);
        // Inspect the next customer without removing them
        System.out.println("Next customer: " + customers.peek());
        // Check whether a customer is waiting
        System.out.println("Is Priya waiting: "
                + customers.contains("Priya"));
        // Serve customers in FIFO order
        System.out.println("\nServing customers:");
        while (!customers.isEmpty()) {
            System.out.println("Served: " + customers.poll());
        }
        // Check the queue after serving everyone
        System.out.println("\nQueue after serving: " + customers);
        System.out.println("Is queue empty: " + customers.isEmpty());
    }
}