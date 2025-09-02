package javaprograms;

public class Arrayshift {

	public static void main(String args[]) {
	
		int n =1;
		
		int arr[] = {11,22,33,44,55,66};
//		
//		for(int i=0; i<n; i++)
//		{
//			int last = arr[arr.length- 1];
//			for(int j=arr.length-1;j>0;j--)
//			{
//				arr[j]= arr[j-1];
//			}
//			 arr[0] = last;
//		}
		
		
		//Left shift
		
		for(int i=0; i<n; i++)
		{
			int first = arr[0];
			
			for(int z=0; z<arr.length-1;z++)
			{
				arr[z]=arr[z+1];
			}
			arr[arr.length-1]=first;
		}
		
		for(int num :arr)
		{
			System.out.println(num + " ");
		}
	}
}
