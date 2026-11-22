import java.util.Hashtable;
import java.util.Map;
public class HashtableOperations {
    public static void main(String[] args) {
        // Create a Hashtable
        Hashtable<Integer, String> students = new Hashtable<>();
        // Add key-value pairs
        students.put(103, "Rahul");
        students.put(101, "Amar");
        students.put(105, "Kiran");
        students.put(102, "Arjun");
        students.put(104, "Ravi");
        System.out.println("Original Hashtable: " + students);
        // Access a value using its key
        System.out.println("Student with ID 101: " + students.get(101));
        // Check whether a key or value exists
        System.out.println("Contains Key 102: " + students.containsKey(102));
        System.out.println("Contains Value Kiran: "
                + students.containsValue("Kiran"));
        // Update a value
        students.put(103, "Suresh");
        System.out.println("After Update: " + students);
        // Add a value only if the key is absent
        students.putIfAbsent(106, "Priya");
        System.out.println("After putIfAbsent: " + students);
        // Remove an entry
        students.remove(105);
        System.out.println("After Removal: " + students);
        // Iterate through entries
        System.out.println("\nStudent Records:");
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        // Display the number of entries
        System.out.println("\nTotal Students: " + students.size());
        // Remove all entries
        students.clear();
        System.out.println("After Clear: " + students);
    }
}