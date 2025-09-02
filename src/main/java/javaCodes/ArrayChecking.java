package javaCodes;

public class ArrayChecking {

	public static void main(String[] args) {
		
		int arr[] = {0,1,2,3,4,5,6,7,8,9,10,11};
		
		
		
		for(int i=0; i< arr.length; i++)
		{
			int num = arr[i];
			boolean flag = true;
			
			if(num % 2 == 0)
			{
				System.out.println("Even Word: " + num );
			}
			else if(num % 2 !=0)
			{
				System.out.println("Odd Word: " + num );
			}
			
			
			if(num<= 1)
			{
				flag= false;
			}
			else
			{
				for(int j=2; j<=num/2 ;j++)
				{
					if(num % j == 0)
					{
						flag= false;
					}
				}
				
				
				
			}
			
			if(flag)
			{
				System.out.println("Prime number: " + num );
			}
			else
			{
				System.out.println("Not a Prime number: " + num );
			}
		}

	}

}
