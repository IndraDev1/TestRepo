package rahulshettyacademy.CucumberFramework;

public class RightShiftArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5}; // Example array
        int n = 6; // Number of times to shift



        // Perform the right shift using array rotation
        for (int i = 0; i < n; i++) {
            int last = arr[arr.length - 1]; // Store the last element
            // Shift all elements to the right by one position
            for (int j = arr.length - 1; j > 0; j--) {
                arr[j] = arr[j - 1];
            }
            arr[0] = last; // Place the last element at the first position
        }

        // Print the shifted array
        System.out.print("Right shifted array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
