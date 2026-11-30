import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
public class ComparatorSorting {
    static class Student {
        private final String name;
        private final int marks;
        Student(String name, int marks) {
            this.name = name;
            this.marks = marks;
        }
        String getName() {
            return name;
        }
        int getMarks() {
            return marks;
        }
        @Override
        public String toString() {
            return name + " (" + marks + ")";
        }
    }
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Rahul", 82));
        students.add(new Student("Amar", 95));
        students.add(new Student("Priya", 88));
        students.add(new Student("Kiran", 95));
        System.out.println("Original list: " + students);
        // Sort by name in ascending order
        students.sort(Comparator.comparing(Student::getName));
        System.out.println("Sorted by name: " + students);
        // Sort by marks in descending order
        students.sort(Comparator.comparingInt(Student::getMarks).reversed());
        System.out.println("Sorted by marks, highest first: " + students);
        // Sort by marks, then by name for ties
        students.sort(
                Comparator.comparingInt(Student::getMarks)
                        .reversed()
                        .thenComparing(Student::getName)
        );
        System.out.println("Marks, then name: " + students);
    }
}