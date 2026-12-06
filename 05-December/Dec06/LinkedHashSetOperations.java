
import java.util.LinkedHashSet;
public class Day111 {
    public static void main(String[] args) {
        // 1. Create LinkedHashSet
        LinkedHashSet<String> languages = new LinkedHashSet<>();
        // 2. Add elements
        languages.add("Java");
        languages.add("Python");
        languages.add("C++");
        languages.add("Java");
        System.out.println("Original Set: " + languages);
        // 3. Add another element
        languages.add("JavaScript");
        System.out.println("After Adding: " + languages);
        // 4. Check element existence
        System.out.println("Contains Python: "
                + languages.contains("Python"));

        // 5. Remove an element
        languages.remove("C++");
        System.out.println("After Removal: " + languages);
        // 6. Get size
        System.out.println("Set Size: " + languages.size());
        // 7. Iterate through LinkedHashSet
        System.out.println("\nProgramming Languages:");

        for (String language : languages) {
            System.out.println(language);
        }
        // 8. Check whether set is empty
        System.out.println("\nIs Empty: " + languages.isEmpty());
        // 9. Remove all elements
        languages.clear();

        System.out.println("After Clear: " + languages);
        System.out.println("Is Empty: " + languages.isEmpty());
    }
}
