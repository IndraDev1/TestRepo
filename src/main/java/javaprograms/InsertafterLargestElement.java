package javaprograms;

public class InsertafterLargestElement {
	public static void main(String[] args) {
		int[] arr = { 10, 5, 8, 40, 15, 25, 30 }; // Sample array
		int newElement = 100; // Element to insert

		int max = arr[0], index = 0;

		// Find the largest element and its index
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];
				index = i;
			}
		}

		// Create a new array with extra space
		int[] newArr = new int[arr.length + 1];

		for (int i = 0; i <= index; i++) { 
		    newArr[i] = arr[i]; // Copy elements before the largest element
		}

		newArr[index + 1] = newElement; // Insert new element after the largest element

		for (int i = index + 1; i < arr.length; i++) { 
		    newArr[i + 1] = arr[i]; // Copy remaining elements
		}
		
		for(int num : newArr)
		{
			System.out.println(num);
		}
	}
}
