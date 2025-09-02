package javaprograms;

import java.util.HashMap;
import java.util.Map;

public class LargestDuplicateNumberInArray {
    public static void main(String[] args) {
        int[] arr = {4, 2, 9, 7, 2, 5, 4, 9, 8, 9};

        HashMap<Integer, Integer> map = new HashMap<>();
        int largestDuplicate = Integer.MIN_VALUE;

        // Count occurrences
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Find the largest number with more than 1 occurrence
        for (int num : map.keySet()) {
            if (map.get(num) > 1 && num > largestDuplicate) {
            	largestDuplicate =num; 
            }
        }
        


        if (largestDuplicate == Integer.MIN_VALUE) {
            System.out.println("No duplicates found");
        } else {
            System.out.println("Largest duplicate number: " + largestDuplicate);
        }
    }
}
