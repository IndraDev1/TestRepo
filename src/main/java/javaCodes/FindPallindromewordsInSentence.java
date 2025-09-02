package javaCodes;

public class FindPallindromewordsInSentence {

	public static void main(String[] args) {
		
		String str = "!@qwe#$123";
		String result= "";
		String digit="";
		String letters="";
		
		for(int i=0; i < str.length();i++)
		{
			if(Character.isDigit(str.charAt(i)))
			{
				digit =digit + str.charAt(i)	;
			}
			else if(Character.isLetter(str.charAt(i)))
			{
				letters =letters + str.charAt(i)	;
			}
		}
		int indexDigit=0;
		int indexLetter=0;
		for(int i=0; i < str.length();i++)
		{
			if(Character.isDigit(str.charAt(i)) && indexLetter < letters.length())
			{
				result= result + letters.charAt( indexLetter++);
			}
			else if(Character.isLetter(str.charAt(i)) &&indexDigit < digit.length())
			{
				result= result + digit.charAt(indexDigit++);
			}
			else
			{
				result= result + str.charAt(i);
			}
		}
		
		System.out.println("Output: " + result);
		
	}

}
