package javaprograms;

import java.util.Arrays;

public class Arrayshifting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = { 1,2,3,4,5,6};
		int n =4;
		
		for(int i=0; i <n; i++)
		{
			int last =arr[arr.length-1];
			
			for(int j=arr.length-1;j>0;j--)
			{
				arr[j] =arr[j-1];
			}
			arr[0] =last;
		}
		 System.out.println(Arrays.toString(arr));
	}

}
