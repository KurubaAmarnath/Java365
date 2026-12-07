
import java.util.TreeSet;

public class PracticeTreeSetOperations{

    public static void main(String[] args) {
        // 1. Create a TreeSet
        TreeSet<Integer> numbers = new TreeSet<>();

        // 2. Add elements
        numbers.add(50);
        numbers.add(20);
        numbers.add(80);
        numbers.add(10);
        numbers.add(40);
        numbers.add(20);
        System.out.println("Original Set: " + numbers);
        // 3. Add another element
        numbers.add(60);
        System.out.println("After Adding: " + numbers);
        // 4. Access first and last elements
        System.out.println("First Element: " + numbers.first());
        System.out.println("Last Element: " + numbers.last());

        // 5. Search for an element
        System.out.println("Contains 40: " + numbers.contains(40));
        // 6. Find lower and higher elements
        System.out.println("Lower than 50: " + numbers.lower(50));
        System.out.println("Higher than 50: " + numbers.higher(50));
        // 7. Find ceiling and floor
        System.out.println("Ceiling of 45: " + numbers.ceiling(45));
        System.out.println("Floor of 45: " + numbers.floor(45));
        // 8. Remove an element
        numbers.remove(20);
        System.out.println("After Removal: " + numbers);
        // 9. Iterate through TreeSet
        System.out.println("\nSorted Elements:");
        for (Integer number : numbers) {
            System.out.println(number);
        }
        // 10. Get size
        System.out.println("\nSet Size: " + numbers.size());
        // 11. Remove first and last elements
        System.out.println("Removed First: " + numbers.pollFirst());
        System.out.println("Removed Last: " + numbers.pollLast());

        System.out.println("Final Set: " + numbers);
        // 12. Clear the set
        numbers.clear();
        System.out.println("After Clear: " + numbers);
        System.out.println("Is Empty: " + numbers.isEmpty());
    }
}
