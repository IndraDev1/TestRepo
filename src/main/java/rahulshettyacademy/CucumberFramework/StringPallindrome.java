package rahulshettyacademy.CucumberFramework;

public class StringPallindrome {
	 public static void main(String[] args) {
		 
		 String str ="Markram level";
		 String temp = str.toLowerCase().replaceAll(" ", "");
		 
		 String reverseString ="";
		 
		 for(int i=temp.length()-1; i>=0; i--)
		 {
			 reverseString= reverseString + temp.charAt(i);
		 }
	 
		 if(temp.equalsIgnoreCase(reverseString))
		 {
			 System.out.println("Pallindrome string " + str);
		 }
		 else
		 {
			 System.out.println(str + " is not a pallindrome");
		 }
	 }

}
