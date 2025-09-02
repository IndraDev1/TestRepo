package javaprograms;

public class CharacterCount {
	
	 public static void main(String[] args) {
		 
		 String str = "Automat@123ion";
		 int digit=0;
		 int alphabets=0;
		 int specialcahracters=0; 
		 
		 for(int i=0; i < str.length(); i++)
		 {
			 char ch = str.charAt(i);
			 
			 if(Character.isDigit(ch))
			 {
				 digit++;
			 }
			 else if(Character.isLetter(ch))
			 {
				 alphabets++;
			 }
			 else
			 {
				 specialcahracters++;
			 }
		 }
		 
		 System.out.println(digit);
		 System.out.println(alphabets);
		 System.out.println(specialcahracters);
	 }

}
