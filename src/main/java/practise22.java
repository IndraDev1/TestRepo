import java.util.Arrays;

public class practise22 {

	public static void main(String[] args) {
		
		int arr[] = {1,2,3,0,1,0,3,0,9,0};
		int count=arr.length-1;
		
		for(int i= arr.length-1; i>=0; i--)
		{
			if(arr[i]!=0)
			{
				arr[count]= arr[i];
				count--;
			}
		}
		while(count>=0)
		{
			arr[count]= 0;
			count--;
		}
		
		System.out.println(Arrays.toString(arr));

	}

}
