
import java.util.PriorityQueue;
public class PracticePriorityQueueOperations{

    public static void main(String[] args) {
        // 1. Create a PriorityQueue
        PriorityQueue<Integer> numbers = new PriorityQueue<>();
        // 2. Add elements
        numbers.add(50);
        numbers.add(20);
        numbers.add(80);
        numbers.add(10);
        numbers.add(40);
       System.out.println("PriorityQueue: " + numbers);
        // 3. Access highest priority element
        System.out.println("Peek Element: " + numbers.peek());
        // 4. Check element existence
        System.out.println("Contains 40: " + numbers.contains(40));
        // 5. Remove highest priority element
        System.out.println("Removed: " + numbers.poll());
        System.out.println("After Poll: " + numbers);
        // 6. Add another element
        numbers.offer(5);
        System.out.println("After Offer: " + numbers);
        // 7. Get queue size
        System.out.println("Queue Size: " + numbers.size());
        // 8. Display elements in priority order
        System.out.println("\nElements in Priority Order:");
        while (!numbers.isEmpty()) {
         System.out.println(numbers.poll());
        }
        // 9. Check whether queue is empty
        System.out.println("\nIs Empty: " + numbers.isEmpty());
    }
}
