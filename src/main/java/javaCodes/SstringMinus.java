package javaCodes;

public class SstringMinus {
	public static void main(String[] args) {
		
		String str ="My name is Soumadip Indra";
		
		String words[]= str.split(" ");
		String result= "";
		
		for(int i=0; i< words.length; i++)
		{
			String word= words[i];
			
			result= result + word.substring(word.length()-2,word.length()-1);
		}
		System.out.println(result);
	}

}
