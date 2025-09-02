package javaCodes;

public class CharactersSwap {

	public static void main(String[] args) {
		
		String str= "abc!@123#$";
		char str1[]= str.toCharArray();
		String digits ="";
		String letters ="";
		
		
		for(int i=0; i< str.length(); i++) {
			
			
			if(Character.isDigit(str.charAt(i)))
			{
				digits = digits + str.charAt(i);
			}
			else if (Character.isLetter(str.charAt(i)))
			{
				letters = letters + str.charAt(i);
			}
				
		}
		
		int digitCount =0;
		int letterCount=0;
		
		
		char digitArray[] = digits.toCharArray();
		char lettersArray[]= letters.toCharArray();
		
		 for (int i = 0; i < str1.length; i++) {
	            if (Character.isLetter(str1[i])) {
	                // Replace letter with digit
	                str1[i] = digitArray[digitCount++];
	            } else if (Character.isDigit(str1[i])) {
	                // Replace digit with letter
	                str1[i] = lettersArray[letterCount++];
	            }
	           
	        }
		 
		 String result = new String(str1);
	        System.out.println("Output: " + result);
		
		

	}

}
