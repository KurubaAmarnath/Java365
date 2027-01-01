
public class ArrayIntersection {
    public static void main(String[] args) {

        int[] arr1 = {1, 2, 2, 3, 4, 5};
        int[] arr2 = {2, 2, 3, 5, 6};

        System.out.println("Common elements:");

        for (int i = 0; i < arr1.length; i++) {
            boolean found = false;
            boolean alreadyPrinted = false;
            // Check whether arr1[i] exists in arr2
            for (int j = 0; j < arr2.length; j++) {
                if (arr1[i] == arr2[j]) {
                    found = true;
                    break;
                }
            }
            // Check whether it was already printed
            for (int k = 0; k < i; k++) {
                if (arr1[i] == arr1[k]) {
                    alreadyPrinted = true;
                    break;
                }
            }
            if (found && !alreadyPrinted) {
                System.out.print(arr1[i] + " ");
            }
        }
    }
}
