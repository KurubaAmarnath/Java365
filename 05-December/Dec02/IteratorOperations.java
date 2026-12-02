import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public class IteratorOperations {
    public static void main(String[] args) {
        List<String> tasks = new ArrayList<>();
        tasks.add("Study Java");
        tasks.add("Practice collections");
        tasks.add("Review notes");
        tasks.add("Solve exercises");
        System.out.println("Original tasks: " + tasks);
        // Traverse the list with an Iterator
        Iterator<String> iterator = tasks.iterator();
        while (iterator.hasNext()) {
            String task = iterator.next();
            System.out.println("Task: " + task);
        }
        // Remove matching elements safely during iteration
        iterator = tasks.iterator();
        while (iterator.hasNext()) {
            String task = iterator.next();
            if (task.equals("Review notes")) {
                iterator.remove();
            }
        }
        System.out.println("After removing a task: " + tasks);
    }
}