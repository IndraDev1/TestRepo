
public class ArrayReverse {
	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4, 5, 6 };
		
		int result[] = new int[arr.length];

		int start = 0;
		int end = arr.length-1;
		int j=0;
		
		
		for(int i= arr.length-1; i>=0; i--)
		{
			result[j]= arr[i];
			j++;
		}
		
//		while(start<end)
//		{
//			int temp=arr[start];
//			arr[start]= arr[end];
//			arr[end]= temp;
//			start++;
//			end--;
//		}
		
		for(int num : result)
		{
			System.out.print(num + " ");
		}

	}

}
