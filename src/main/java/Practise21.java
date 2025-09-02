
public class Practise21 {
	public static void main(String[] args) {
		
		int arr[] = {1,2,3,0,1,0,3,0,9,0};
		int count=0;
		
		for(int i=0; i<arr.length;i++)
		{
			if(arr[i]!=0)
			{
				arr[count]= arr[i];
				count++;
			}
		}
		
		while(count<arr.length)
		{
			arr[count]= 0;
			count++;
		}
		
		for(int j : arr)
		{
			System.out.print(j);
		}
	}

}
