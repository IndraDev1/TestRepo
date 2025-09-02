package javaprograms;

import java.util.Arrays;

public class Reverselargestword {
	  public static void main(String[] args) {
		  
		  String str= "reverse the biggest word";
		  
		  String words[]= str.split(" ");
		  int maxlength=0;
		  String bigword="";
		  String result="";
		  //List<String> bigwords = new A
		  for(int i=0; i<words.length;i++)
		  {
			  String reverseWord="";
			  String word =words[i];
			  if(words[i].length()> maxlength)
			  {
				  maxlength=words[i].length();
				  bigword= words[i];
				  
			  }
			  if(word.equals(bigword))
			  {
				  for(int j= word.length()-1;j>=0;j--)
				  {
					  reverseWord= reverseWord + word.charAt(j);
				  }
				  result =result +reverseWord + " ";
			  }
			  else
			  {
				  result =result +word + " ";
			  }
			  
		  }
		  System.out.println(result);
	  }

}
