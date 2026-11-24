import java.util.ArrayDeque;
import java.util.Deque;
public class DequeOperations {
    public static void main(String[] args) {
        // ArrayDeque implements the Deque interface
        Deque<String> tasks = new ArrayDeque<>();
        // Add elements at both ends
        tasks.addFirst("Study Java");
        tasks.addLast("Practice coding");
        tasks.offerFirst("Review notes");
        tasks.offerLast("Solve exercises");
        System.out.println("Deque: " + tasks);
        // Inspect the first and last elements
        System.out.println("First task: " + tasks.peekFirst());
        System.out.println("Last task: " + tasks.peekLast());
        // Remove elements from both ends
        System.out.println("Removed first: " + tasks.pollFirst());
        System.out.println("Removed last: " + tasks.pollLast());
        System.out.println("After removals: " + tasks);
        // Use the deque as a stack
        tasks.push("Read documentation");
        System.out.println("After push: " + tasks);
        System.out.println("Popped: " + tasks.pop());
        // Check and clear
        System.out.println("Contains Practice coding: "
                + tasks.contains("Practice coding"));
        System.out.println("Size: " + tasks.size());
        tasks.clear();
        System.out.println("After clear: " + tasks);
        System.out.println("Is empty: " + tasks.isEmpty());
    }
}