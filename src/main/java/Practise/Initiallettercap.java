package Practise;

public class Initiallettercap {

	public static void main(String[] args) {
		
		String str= "My name is soumadip indra";
		
		String words[] = str.split(" ");
		String result= "";
		
		for(int i=0; i < words.length; i++)
		{
			String word = words[i];
			word= word.substring(0,1) + word.substring(1,2).toUpperCase() + word.substring(2);
			result= result + word + " ";
		}
		System.out.println(result);
	}

}
