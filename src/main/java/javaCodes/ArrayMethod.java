package javaCodes;

import java.util.Arrays;

public class ArrayMethod {

	public static void main(String[] args) {
		
		int arr[] = {1,2,5,6,9,3};
		
		int thirdlargest = arraySort(arr);
		
		System.out.println("Third Largest: " + thirdlargest );
		
		
	}	
		
		
		public static int arraySort(int arr[])
		{
			Arrays.sort(arr);
			
			
			return arr[arr.length -3];
			
		}

	

}
