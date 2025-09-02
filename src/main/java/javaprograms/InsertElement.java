package javaprograms;

import java.util.Arrays;

public class InsertElement {

	public static void main(String[] args) {
		
		int arr[] = {1,2,3,4,6};
		int element=5;
		int index =0;
		
		for(int i=0; i <arr.length;i++)
		{
			if(arr[i] == 4)
			{
				index = i;
			}
		}
		
		int newArr[] = new int[arr.length+1];
		
		for(int i=0; i<=index; i++)
		{
			newArr[i] = arr[i];
		}
		
		newArr[index+1]= element;
		
		for(int i=index+1; i<arr.length;i++)
		{
			newArr[i +1]= arr[i];
		}
		
		for(int num : newArr)
		{
			 System.out.println(num + " ");	
		}

	}

}
