package javaprograms;

import java.util.Arrays;

public class ArraySort {

	public static void main(String args[]) {
	
		int sum =0;
		int sum1=0;
		int arr[] = {2,4,1,3,5,6};
		
		Arrays.sort(arr);
		
        int thirdlargest = arr[arr.length-3];
        System.out.println("Third Largest " + thirdlargest);
		for(int i=0; i<4;i++)
		{
			sum= sum + arr[i];
			
		}
		System.out.println(sum + " ");
		
		for(int i= arr.length-1; i>=arr.length-4; i--)
		{
			sum1= sum1+ arr[i];
		}
		System.out.println(sum1 + " ");
		System.out.println("REVERSE");
		
		for(int j= arr.length-1;j>=0;j--)
		{
			System.out.println(arr[j] + " ");
		}
//		int largest = arr[arr.length-1];
//		int smallest = arr[0];
//		
//		System.out.println(largest + " ");
//		System.out.println(smallest + " ");
	}
}
