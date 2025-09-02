package javaCodes;

public class prime2 {

	public static void main(String[] args) {
		
		
		int count=0;
		int num=2;
		
		for(num =2; num<=11; num++ )
		{
			boolean isprime= true;
			
			for(int i=2; i<=num/2; i++)
			{
				if(num%i==0)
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
		
		}
		System.out.println("Count" +count);

	}

}
