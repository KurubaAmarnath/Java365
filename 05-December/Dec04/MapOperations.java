import java.util.HashMap;
import java.util.Map;
public class MapOperations {
    public static void main(String[] args) {
        Map<String, Integer> scores = new HashMap<>();
        // Add entries
        scores.put("Amar", 92);
        scores.put("Rahul", 85);
        scores.put("Priya", 96);
        System.out.println("Scores: " + scores);
        // Retrieve a value
        System.out.println("Rahul's score: " + scores.get("Rahul"));
        // Provide a default when a key is absent
        System.out.println("Kiran's score: "
                + scores.getOrDefault("Kiran", 0));
        // Check for a key or value
        System.out.println("Has Priya: " + scores.containsKey("Priya"));
        System.out.println("Has score 92: " + scores.containsValue(92));
        // Update an existing value
        scores.put("Rahul", 89);
        System.out.println("After update: " + scores);
        // Add only if absent
        scores.putIfAbsent("Kiran", 78);
        System.out.println("After adding Kiran: " + scores);
        // Iterate through entries
        System.out.println("\nStudent scores:");
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        // Remove an entry
        scores.remove("Priya");
        System.out.println("\nAfter removing Priya: " + scores);
    }
}