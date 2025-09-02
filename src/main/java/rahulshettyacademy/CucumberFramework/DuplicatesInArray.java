package rahulshettyacademy.CucumberFramework;

import java.util.HashSet;

public class DuplicatesInArray {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 3, 7, 9, 1, 5}; // Example array
        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int num : arr) {
            if (seen.contains(num)) {
                duplicates.add(num); // Add to duplicates if already seen
            } else {
                seen.add(num); // Otherwise, add to seen
            }
        }

        System.out.println("Duplicate elements: " + duplicates);
        System.out.println("Duplicate elements: " + seen);
    }
}
