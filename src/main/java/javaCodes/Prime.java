package javaCodes;

public class Prime {

	public static void main(String[] args) {
		
		
		
		
		int num= 2;
		int count=0;
		
		while(count <100)
		{
			
			boolean isprime = true;
			
			for(int i=2; i <=num/2; i++)
			{
				if(num%i ==0)
				{
					isprime= false;
					break;
				}
			}
			
			if(isprime)
			{
				System.out.println(num + " ");
				count++;
			}

			num++;
			
		}

		System.out.println("Count" +count);
	}

}
