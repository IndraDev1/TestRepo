package javaCodes;

public class Pallindrome {
	public static void main(String[] args) {
		
		String str= "  abc cbaa   ";
		
		String temp= str.replaceAll(" ", "").toLowerCase();
		String reversed ="";
		for(int i= temp.length()-1; i>=0;i--)
		{
			reversed = reversed + temp.charAt(i);
		}
		
		if(reversed.equalsIgnoreCase(temp))
		{
			 System.out.println("Pallindrome");
		}
		else
		{
			System.out.println("Not Pallindrome");
		}
	}

}
