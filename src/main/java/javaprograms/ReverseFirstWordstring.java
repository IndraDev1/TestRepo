package javaprograms;

public class ReverseFirstWordstring {
	
	 public static void main(String[] args) {
		 
		 String str= "RESULT name is Soumadip";
		 String words[] = str.split(" ");
		 String result =" ";
		 for(int i=0; i < words.length;i++) {
			 String word= words[i];
			 String reverseWord ="";
			 if(words[i] == words[0])
			 {
					for(int j= word.length()-1; j>=0;j--)
					{
						reverseWord = reverseWord + word.charAt(j);
					}
					result = result + reverseWord + " ";
			 }
			 else {
				 result = result + word + " ";
			 }
			 

		 }
		 System.out.println(result);
	 }

}
