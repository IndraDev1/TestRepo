package rahulshettyacademy.CucumberFramework;
public class ShiftZerosToLeft {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12, 0, 5,0,10,9,8,0}; // Example array

        int nonZeroIndex = arr.length - 1; // Initialize to the end of the array

        // Traverse the array from the end to the start
        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] != 0) {
                arr[nonZeroIndex] = arr[i]; // Place non-zero element at nonZeroIndex
                nonZeroIndex--; // Move the index left for the next non-zero element
            }
        }

        // Fill remaining positions with zeros
        while (nonZeroIndex >= 0) {
            arr[nonZeroIndex] = 0;
            nonZeroIndex--;
        }

        // Print the modified array
        System.out.print("Array after shifting zeros to the left: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
