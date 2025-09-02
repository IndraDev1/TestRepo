package javaprograms;

import java.util.Arrays;

public class MooveEvenLeft {
    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 4, 7, 6, 8, 5,101,108};

        int[] result = new int[arr.length]; // Temporary array
        int evenIndex = 0, oddIndex = arr.length - 1;

        // Traverse the array and place evens at the start, odds at the end
        for (int num : arr) {
            if (num % 2 == 0) {
                result[evenIndex++] = num; // Place even numbers at the start
            }
        }

        // Place odd numbers at the remaining positions
        for (int num : arr) {
            if (num % 2 != 0) {
                result[evenIndex++] = num;
            }
        }

        // Print the modified array
        System.out.println("Array after moving evens to the left: " + Arrays.toString(result));
    }
}
