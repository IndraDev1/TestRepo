package javaprograms;

public class stringManupulation {

	static {
		System.out.println("Static block executed!");
	}

	public static void main(String args[]) {
		
		
		String str = "l e v  e      l     ";
		String temp = str.toLowerCase().replaceAll(" ", "");
		String reverse= "";
		for(int i= temp.length()-1; i>=0; i--)
		{
			reverse= reverse + temp.charAt(i);
		}
		
		if(temp.equalsIgnoreCase(reverse))
		{
			System.out.println("Pallindrome");
		}
		else
		{
			System.out.println("Not Pallindrome");
		}
		//System.out.println("the reverse of " + str + " is " +reverse);
	}
	
	

}
