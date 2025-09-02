public class subarrayWithGivenSum {
    public static void main(String[] args) {
        int[] arr = {1, 4, 20, 3, 10, 5};
        int targetSum = 15;

        for (int i = 0; i < arr.length-1; i++) {
            for (int j = 1; j < arr.length; j++) {
                //sum += arr[j]; // Add current element to sum

                if (arr[i] + arr[j] == targetSum) {
                    System.out.println("Subarray found from index " + i + " to " + j);
                    return; // Stop at first match
                }
            }
        }

        System.out.println("No subarray found");
    }
}