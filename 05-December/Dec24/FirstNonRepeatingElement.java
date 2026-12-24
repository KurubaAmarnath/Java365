
public class FirstNonRepeatingElement {

    public static void main(String[] args) {
        int[] arr = {4, 5, 1, 2, 1, 4, 5};
        int result = -1;

        for (int i = 0; i < arr.length; i++){
            int count = 0;
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }
            if (count == 1){
                result = arr[i];
                break;
            }
        }
        if (result != -1) {
            System.out.println("First non-repeating element: " + result);
        } else {
            System.out.println("No non-repeating element found.");
        }
    }
}
