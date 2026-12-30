
public class MaximumSubarraySum {
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int currentSum = arr[0];
        int maximumSum = arr[0];
        for (int i = 1; i < arr.length; i++) {
            currentSum = Math.max(arr[i],
                                 currentSum + arr[i]);
            maximumSum = Math.max(maximumSum, currentSum);
        }
        System.out.println("Maximum subarray sum: " + maximumSum);
    }
}
