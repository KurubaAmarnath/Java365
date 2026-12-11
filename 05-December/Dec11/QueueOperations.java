
import java.util.ArrayDeque;

public class QueueOperations {

    public static void main(String[] args) {

        // 1. Create a Queue using ArrayDeque
        ArrayDeque<Integer> queue = new ArrayDeque<>();

        // 2. Insert elements
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);

        System.out.println("Original Queue: " + queue);

        // 3. View the front element
        System.out.println("Front Element: " + queue.peek());

        // 4. Check element existence
        System.out.println("Contains 30: " + queue.contains(30));

        // 5. Remove the front element
        System.out.println("Removed Element: " + queue.poll());

        System.out.println("After Removal: " + queue);

        // 6. Insert another element
        queue.offer(50);

        System.out.println("After Insertion: " + queue);

        // 7. Display queue size
        System.out.println("Queue Size: " + queue.size());

        // 8. Traverse the queue
        System.out.println("\nQueue Elements:");

        for (Integer element : queue) {
            System.out.println(element);
        }

        // 9. Remove all elements
        queue.clear();

        System.out.println("After Clear: " + queue);
        System.out.println("Is Empty: " + queue.isEmpty());
    }
}
