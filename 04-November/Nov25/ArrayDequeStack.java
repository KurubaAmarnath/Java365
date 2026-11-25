import java.util.ArrayDeque;
import java.util.Deque;
public class ArrayDequeStack {
    public static void main(String[] args) {

        // Use ArrayDeque thrugh the Deque interface
        Deque<String> books = new ArrayDeque<>();
        // Push items onto the top of the stack
        books.push("Java Basics");
        books.push("Data Structures");
        books.push("Algorithms");
        System.out.println("Stack: " + books);
        System.out.println("Top item: " + books.peek());
        // Search for an item
        System.out.println("Contains Java Basics: "
                + books.contains("Java Basics"));
        // Pop items from the top
        System.out.println("Removed: " + books.pop());
        System.out.println("Stack after pop: " + books);
        // Add another item
        books.push("Collections Framework");
        System.out.println("After push: " + books);
        // Remove all items in LIFO order
        System.out.println("\nRemoving items:");
        while (!books.isEmpty()) {
            System.out.println(books.pop());
        }
        System.out.println("Is stack empty: " + books.isEmpty());
    }
}