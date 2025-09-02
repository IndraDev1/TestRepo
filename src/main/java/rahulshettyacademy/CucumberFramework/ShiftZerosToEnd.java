package rahulshettyacademy.CucumberFramework;

import java.util.Arrays;

public class ShiftZerosToEnd {
    public static void main(String[] args) {
        int[] arr = {0, 3, 0, 1, 12, 0, 5}; // Example array

        int nonZeroIndex = 0; // Pointer to place the next non-zero element

        // Step 1: Move all non-zero elements to the front
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[nonZeroIndex] = arr[i]; // Place non-zero element at nonZeroIndex
                nonZeroIndex++; // Move to the next position
            }
        }

        // Step 2: Fill the rest of the array with zeros
        while (nonZeroIndex < arr.length) {
            arr[nonZeroIndex] = 0;
            nonZeroIndex++;
        }

        // Print the modified array
        System.out.print("Array after shifting zeros to the end: ");
        for (int num : arr) {
            System.out.print(num + " ");
           // System.out.print(Arrays.toString(arr));
        }
    }
}
