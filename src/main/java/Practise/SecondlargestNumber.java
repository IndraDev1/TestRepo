package Practise;

public class SecondlargestNumber {

	public static void main(String[] args) {
		
		int arr[]= {1,2,3,4,5,6,6,7,1,6};
		int largest=0;
		int secondlargest=0;
		for(int i=0; i<arr.length;i++)
		{
			if(arr[i]> largest)
			{
			secondlargest= largest;
			largest=arr[i];
			}
			else if(arr[i]>secondlargest && arr[i] != largest)
			{
				secondlargest =arr[i];
			}
	

		}
			
         System.out.println(secondlargest);
	}

}
