
public class ArrayUnion {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 2, 3, 4};
        int[] arr2 = {3, 4, 5, 6};
        System.out.println("Union of arrays:");
        // Print unique elements from first array
        for (int i = 0; i < arr1.length; i++) {
            boolean alreadyPrinted = false;
            for (int j = 0; j < i; j++) {
                if (arr1[i] == arr1[j]) {
                    alreadyPrinted = true;
                    break;
                }
            }
            if (!alreadyPrinted) {
                System.out.print(arr1[i] + " ");
            }
        }
        // Print unique elements from second array
        for (int i = 0; i < arr2.length; i++) {
            boolean alreadyPrinted = false;
            // Check duplicates in second array
            for (int j = 0; j < i; j++) {
                if (arr2[i] == arr2[j]) {
                    alreadyPrinted = true;
                    break;
                }
            }
            // Check whether element exists in first array
            for (int j = 0; j < arr1.length; j++) {
                if (arr2[i] == arr1[j]) {
                    alreadyPrinted = true;
                    break;
                }
            }
            if (!alreadyPrinted) {
                System.out.print(arr2[i] + " ");
            }
        }
    }
}
