package javaCodes;

public class StringWords {
	public static void main(String[] args) {
		
		String str= "I live in India . India is my country";
		String words[]= str.split(" ");
		System.out.println(words.length);
		String result= "";
		String result1= "";
		
		for(int i= words.length-1; i>=0;i--)
		{
			result= result + words[i] + " ";
		}
		
		System.out.println(result);
		
		for(int i=0; i< words.length; i++)
		{
			String word= words[i];
			String reverseWord="";
			
			for(int j = word.length()-1; j>=0;j--)
			{
				reverseWord = reverseWord + word.charAt(j);
			}
			result1 = result1 + reverseWord + " ";
		}
		System.out.println(result1);
		
	}

}
