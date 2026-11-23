import java.util.PriorityQueue;
public class PriorityQueueOperations {
    public static void main(String[] args) {
        // Create a PriorityQueue
        PriorityQueue<Integer> numbers = new PriorityQueue<>();
        // Add elements
        numbers.add(40);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);
        numbers.add(50);
        System.out.println("PriorityQueue: " + numbers);
        // Inspect the head without removing it
        System.out.println("Head element: " + numbers.peek());
        // Check whether an element exists
        System.out.println("Contains 30: " + numbers.contains(30));
        // Remove the head element
        System.out.println("Removed element: " + numbers.poll());
        System.out.println("After poll: " + numbers);
        // Remove a specific element
        numbers.remove(40);
        System.out.println("After removing 40: " + numbers);
        // Add another element
        numbers.offer(15);
        System.out.println("After adding 15: " + numbers);
        // Poll elements in priority order
        System.out.println("\nElements in priority order:");
        while (!numbers.isEmpty()) {
            System.out.println(numbers.poll());
        }
        System.out.println("Is empty: " + numbers.isEmpty());
    }
}