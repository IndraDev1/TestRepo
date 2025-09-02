package javaprograms;

public class aarrayInsertion {
	
	public static void main(String[] args) {
		
		 int arr[] = new int[10]; // Array with extra space

	        // Initializing existing values
	        arr[0] = 1;
	        arr[1] = 2;
	        arr[2] = 4;
	        arr[3] = 5;
	        arr[4] = 6;
		int element= 3;
		int pos=3;
		int length =5;
		
		for(int i= arr.length-1; i>=pos; i--)
		{
			arr[i] =arr[i-1];
		}
		arr[pos]=element;
		length++;
		
		for(int i=0; i<length;i++)
		{
			System.out.println(arr[i] + " ");
		}
		
		}
	}
		 
		
