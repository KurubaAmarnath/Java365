
import java.util.Arrays;
public class RotateArrayRight {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        int n = arr.length;
        k = k % n;
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[(i + k) % n] = arr[i];
        }
        System.out.println("Original array: " +
                Arrays.toString(arr));

        System.out.println("Rotated array: " +
                Arrays.toString(result));
    }
}
