import java.util.Vector;
public class VectorOperations {
    public static void main(String[] args) {
        // Create a Vector
        Vector<String> students = new Vector<>();
        // Add elements
        students.add("Amar");
        students.add("Rahul");
        students.add("Priya");
        students.add("Kiran");
        System.out.println("Students: " + students);
        // Access an element
        System.out.println("Student at index 1: " + students.get(1));
        System.out.println("First student: " + students.firstElement());
        System.out.println("Last student: " + students.lastElement());
        // Update an element
        students.set(2, "Ananya");
        System.out.println("After update: " + students);
        // Search for an element
        System.out.println("Contains Rahul: " + students.contains("Rahul"));
        System.out.println("Index of Kiran: " + students.indexOf("Kiran"));
        // Remove an element
        students.remove("Rahul");
        System.out.println("After removal: " + students);
        // Iterate through the Vector
        System.out.println("\nStudent names:");
        for (String student : students) {
            System.out.println(student);
        }
        // Display size and capacity
        System.out.println("\nSize: " + students.size());
        System.out.println("Capacity: " + students.capacity());
        // Clear the Vector
        students.clear();
        System.out.println("After clear: " + students);
        System.out.println("Is empty: " + students.isEmpty());
    }
}