package javaprograms;

import java.util.Arrays;

public class AARArayPrograms {
	
	public static void main(String args[]) {
	
		int arr[] = {11,2,3,4,5,0,6,0};
		int index =arr.length-1;
		for(int i=arr.length-1; i>= 0; i--)
		{
			if(arr[i] !=0)
			{
				arr[index--] =arr[i];
			}
		}
		
		while(index>=0)
		{
			arr[index--]= 0;
		}

		
		for(int num :arr)
		{
			System.out.println(num + " ");
		}
	}
	
	
	

}
