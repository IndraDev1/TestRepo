package javaprograms;

public class DeletionElementInArray {

	public static void main(String[] args) {
		
		int arr[]= {1,3,5,7,9,0};
		
		int max = arr[0];
		int index =0;
		
		for (int i=0; i< arr.length; i++)
		{
			if(arr[i] >max)
			{
				max =arr[i];
				index =i;
				
			}
		}
		
		 for(int i= index;i<arr.length-1; i++)
		 {
			 arr[i]= arr[i+1];
		 }
		 
		 for(int i= 0;i<arr.length-1; i++)
		 {
			 System.out.println(arr[i] + " ");
		 }
	}
}
