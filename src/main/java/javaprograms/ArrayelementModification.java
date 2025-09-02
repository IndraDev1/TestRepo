package javaprograms;

import java.util.Scanner;

public class ArrayelementModification {
    public static void main(String[] args) {
 
        int[] arr = {10, 20, 30, 40, 50};
        int pos= 3;
        int size=arr.length;


        // Validate position
//        if (pos < 0 || pos >= size) {
//            System.out.println("Invalid position!");
//            return;
//        }

        // Shift elements to the left to overwrite the deleted element
        for (int i = pos; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }

        size--; // Reduce the size after deletion

        // Print updated array
        System.out.print("Array after deletion: ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

