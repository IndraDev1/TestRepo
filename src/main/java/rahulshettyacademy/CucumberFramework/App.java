package rahulshettyacademy.CucumberFramework;

import java.util.HashSet;

public class App {
  public static void main(String[] args) {
	  
	  String str = "aabbcccddryu qwwetry";
	  String resultString ="";
	  HashSet<Character> cset = new HashSet<>();
	  for(int i=0; i< str.length(); i++)
	  {
		  char ch= str.charAt(i);
		  if(ch != ' ')
		  {
			  if(cset.add(ch))
			  {
				  resultString =resultString + ch;  
			  }
		  }
		  
	  }
    System.out.println(resultString);
  }
}
