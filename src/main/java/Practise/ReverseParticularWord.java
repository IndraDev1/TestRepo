package Practise;

public class ReverseParticularWord {

	public static void main(String[] args) {
		
		String str= "My name is Soumadip Indra";
		
		String words[]= str.split(" ");
		String result= "";
		for(int i=0; i <words.length; i++)
		{
			String word= words[i];
			String reverseWord="";
			if(word.equals("Soumadip"))
			{
				for(int j= word.length()-1; j>=0;j--)
				{
					reverseWord= reverseWord + word.charAt(j);
				}
				result= result + reverseWord + " ";
			}
			else
			{
				result= result + word + " ";
			}
		}
           System.out.println(result);
	}

}
