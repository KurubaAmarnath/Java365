import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class CollectionsUtilityOperations {
    public static void main(String[] args) {
        List<String> students = new ArrayList<>();
        students.add("Rahul");
        students.add("Amar");
        students.add("Kiran");
        students.add("Priya");
        students.add("Amar");
        System.out.println("Original list: " + students);
        // Sort alphabetically
        Collections.sort(students);
        System.out.println("Sorted list: " + students);
        // Search a sorted list
        int index = Collections.binarySearch(students, "Kiran");
        System.out.println("Index of Kiran: " + index);
        // Find the smallest and largest elements
        System.out.println("First alphabetically: "
                + Collections.min(students));
        System.out.println("Last alphabetically: "
                + Collections.max(students));
        // Count occurrences
        System.out.println("Amar appears "
                + Collections.frequency(students, "Amar") + " times");
        // Reverse the list
        Collections.reverse(students);
        System.out.println("Reversed list: " + students);
    }
}