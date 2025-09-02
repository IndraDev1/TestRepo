package javaprograms;

import java.util.Arrays;

public class addOneToArray {
    public static void main(String[] args) {
    	  int[] arr = {8, 8, 9};
          int n = arr.length;

          for (int i = n - 1; i >= 0; i--) {
              if (arr[i] < 9) {
                  arr[i]++;
                  System.out.println(Arrays.toString(arr));
                  return; // Done
              }
              arr[i] = 0; // Carry over
          }

          // If all were 9, e.g., [9, 9, 9] → [1, 0, 0, 0]
          int[] newArr = new int[n + 1];
          newArr[0] = 1;
          System.out.println(Arrays.toString(newArr));
      }
  }