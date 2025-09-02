package rahulshettyacademy.CucumberFramework;

public class erractise_StringReverse {
	public static void main(String args[])
	{
		String str = "M a r k r a m ";
		String temp= str.toLowerCase().trim();
		String reverse = "";
		
		for(int i=temp.length()-1; i>=0; i--)
		{
			reverse = reverse + temp.charAt(i);
		}
		
		System.out.println("The reverse string is:" + reverse);
		
		if(temp.equalsIgnoreCase(reverse))
		{
			System.out.println( str + " is a pallindrome string");
		}
		else
		{
			System.out.println( str + " is not a pallindrome string");
		}
	}


}
