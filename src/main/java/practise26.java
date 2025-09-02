
public class practise26 {

	public static void main(String[] args) {
		
		
		String str= "My name is Soumadip Indra";
		String result="";
		
		String words[]= str.split(" ");
		
		for(int i=0; i<words.length;i++)
		{
			String word= words[i];
			String reverseword="";
			
			for(int j=word.length()-1;j>=0;j--)
			{
				reverseword=reverseword +word.charAt(j);
			}
			
			result = result + reverseword + " ";
		}
		System.out.println(result);

	}

}
