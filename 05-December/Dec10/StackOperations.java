
import java.util.ArrayDeque;

public class StackOperations {

    public static void main(String[] args) {

        // 1. Create a Stack using ArrayDeque
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        // 2. Push elements
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        System.out.println("Stack: " + stack);

        // 3. View the top element
        System.out.println("Top Element: " + stack.peek());

        // 4. Search for an element
        System.out.println("Contains 20: " + stack.contains(20));

        // 5. Pop an element
        System.out.println("Popped Element: " + stack.pop());

        System.out.println("After Pop: " + stack);

        // 6. Push another element
        stack.push(50);

        System.out.println("After Push: " + stack);

        // 7. Get stack size
        System.out.println("Stack Size: " + stack.size());

        // 8. Display elements
        System.out.println("\nStack Elements:");

        for (Integer element : stack) {
            System.out.println(element);
        }

        // 9. Remove all elements
        stack.clear();

        System.out.println("After Clear: " + stack);
        System.out.println("Is Empty: " + stack.isEmpty());
    }
}
