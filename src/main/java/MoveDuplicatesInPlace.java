
import java.util.Arrays;

public class MoveDuplicatesInPlace {
    public static void main(String[] args) {
        int[] arr = {1,1,1,2,3,4,5,6,5,6,7,7,8}; // Input array
        int n = arr.length;
        int index = 0; // Pointer to place unique elements

        // Outer loop: Check each element
        for (int i = 0; i < n; i++) {
            boolean isDuplicate = false;

            // Inner loop: Check if arr[i] is already in the unique section
            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    isDuplicate = true; // Found a duplicate
                    break;
                }
            }

            // If it's not a duplicate, place it in the front section
            if (!isDuplicate) {
                int temp = arr[index];
                arr[index] = arr[i];
                arr[i] = temp;
                index++; // Move the index forward
            }
        }

        // Print final array
        System.out.println(Arrays.toString(arr));
    }
}