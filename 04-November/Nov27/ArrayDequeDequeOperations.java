import java.util.ArrayDeque;
import java.util.Deque;
public class ArrayDequeDequeOperations {
    public static void main(String[] args) {
        Deque<String> tasks = new ArrayDeque<>();
        // Add tasks at both ends
        tasks.offerFirst("Review Java");
        tasks.offerLast("Practice coding");
        tasks.offerFirst("Read notes");
        tasks.offerLast("Solve exercises");
        System.out.println("Deque: " + tasks);
        // Inspect both ends
        System.out.println("First task: " + tasks.peekFirst());
        System.out.println("Last task: " + tasks.peekLast());
        // Remove from both ends
        System.out.println("Removed first: " + tasks.pollFirst());
        System.out.println("Removed last: " + tasks.pollLast());
        System.out.println("After removals: " + tasks);
        // Add and remove one more item
        tasks.addFirst("Study collections");
        System.out.println("After adding at the front: " + tasks);
        System.out.println("Removed from the front: " + tasks.removeFirst());
        System.out.println("Final deque: " + tasks);
        System.out.println("Number of tasks left: " + tasks.size());
        tasks.clear();
        System.out.println("Is deque empty: " + tasks.isEmpty());
    }
}