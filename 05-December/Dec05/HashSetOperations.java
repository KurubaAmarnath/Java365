
import java.util.HashSet;
public class Day110 {
    public static void main(String[] args) {
        // 1. Create a HashSet
        HashSet<String> subjects = new HashSet<>();
        // 2. Add elements
        subjects.add("Java");
        subjects.add("Python");
        subjects.add("SQL");
        subjects.add("Java");
        System.out.println("Original Set: " + subjects);
        // 3. Check element existence
        System.out.println("Contains Java: "
                + subjects.contains("Java"));
        // 4. Remove an element
        subjects.remove("SQL");
        System.out.println("After Removal: " + subjects);
        // 5. Find size
        System.out.println("Set Size: " + subjects.size());
        // 6. Iterate through HashSet
       System.out.println("\nSubjects:");
        for (String subject : subjects) {
            System.out.println(subject);
        }
        // 7. Check whether set is empty
        System.out.println("\nIs Empty: " + subjects.isEmpty());
        // 8. Add another element
        subjects.add("C++");
        // 9. Clear all elements
        subjects.clear();
        System.out.println("After Clear: " + subjects);
        System.out.println("Is Empty: " + subjects.isEmpty());
    }
}
