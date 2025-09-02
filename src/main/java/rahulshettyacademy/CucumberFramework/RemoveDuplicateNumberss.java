package rahulshettyacademy.CucumberFramework;

import java.util.Arrays;
import java.util.HashSet;

public class RemoveDuplicateNumberss {
    public static void main(String[] args) {
        int[] numbers = {1, 3, 5, 3, 7, 9, 1, 5}; // Example array with duplicates

        HashSet<Integer> uniqueNumbers = new HashSet<>();
        for (int num : numbers) {
            uniqueNumbers.add(num); // Adds only unique elements
        }

        // Convert the HashSet back to an array if needed
        int[] result = new int[uniqueNumbers.size()];
        int index = 0;
        for (int num : uniqueNumbers) {
            result[index++] = num; // Populate the array
        }
        System.out.println("Array without duplicates: " + Arrays.toString(result));
    }
}
