
import java.util.ArrayDeque;

public class PracticeArrayDequeOperations{

    public static void main(String[] args) {

        // 1. Create an ArrayDeque
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        // 2. Insert elements
        deque.add(10);
        deque.add(20);
        deque.add(30);

        System.out.println("Original Deque: " + deque);

        // 3. Insert at the beginning
        deque.addFirst(5);
        System.out.println("After addFirst(): " + deque);

        // 4. Insert at the end
        deque.addLast(40);
        System.out.println("After addLast(): " + deque);

        // 5. Access first and last elements
        System.out.println("First Element: " + deque.getFirst());
        System.out.println("Last Element: " + deque.getLast());

        // 6. Remove first element
        System.out.println("Removed First: " + deque.removeFirst());

        // 7. Remove last element
        System.out.println("Removed Last: " + deque.removeLast());

        System.out.println("After Removal: " + deque);

        // 8. Offer operations
        deque.offerFirst(1);
        deque.offerLast(50);

        System.out.println("After Offer: " + deque);

        // 9. Peek operations
        System.out.println("Peek First: " + deque.peekFirst());
        System.out.println("Peek Last: " + deque.peekLast());

        // 10. Check element existence
        System.out.println("Contains 20: " + deque.contains(20));

        // 11. Iterate through deque
        System.out.println("\nDeque Elements:");

        for (Integer number : deque) {
            System.out.println(number);
        }

        // 12. Get size
        System.out.println("Deque Size: " + deque.size());

        // 13. Remove all elements
        deque.clear();

        System.out.println("After Clear: " + deque);
        System.out.println("Is Empty: " + deque.isEmpty());
    }
}
