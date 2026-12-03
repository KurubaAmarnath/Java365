import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
public class ListIteratorOperations {
    public static void main(String[] args) {
        List<String> topics = new ArrayList<>();
        topics.add("Variables");
        topics.add("Loops");
        topics.add("Arrays");
        System.out.println("Original list: " + topics);
        // Traverse forward and update an element
        ListIterator<String> iterator = topics.listIterator();
        while (iterator.hasNext()) {
            String topic = iterator.next();
            if (topic.equals("Loops")) {
                iterator.set("Collections");
            }
        }
        System.out.println("After update: " + topics);
        // Insert an element while traversing
        iterator = topics.listIterator();
        while (iterator.hasNext()) {
            String topic = iterator.next();
            if (topic.equals("Collections")) {
                iterator.add("Iterators");
            }
        }
        System.out.println("After insertion: " + topics);
        // Traverse backward
        System.out.println("\nTopics in reverse:");
        while (iterator.hasPrevious()) {
            System.out.println(iterator.previous());
        }
    }
}