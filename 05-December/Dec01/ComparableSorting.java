import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class ComparableSorting {
    static class Student implements Comparable<Student> {
        private final String name;
        private final int marks;
        Student(String name, int marks) {
            this.name = name;
            this.marks = marks;
        }
        @Override
        public int compareTo(Student other) {
            return Integer.compare(this.marks, other.marks);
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
        students.add(new Student("Kiran", 76));
        System.out.println("Original list: " + students);
        // Uses each Student's natural order, defined by compareTo
        Collections.sort(students);
        System.out.println("Sorted by marks, lowest first: " + students);
    }
}