import java.util.ArrayList;
import java.util.List;

public class Infosys3 {

	public static void main(String[] args) {
		 String str= "My name is soumadip";
		 List<Character> letters = new ArrayList<>();
		 
		 char ch[] =str.toCharArray();
		 
		 for(char c : ch)
		 {
			 if(c!= ' ')
			 {
				 letters.add(c);
			 }
		 }
		 List<Character> reverseLetters = new ArrayList<>();
		 
		 for(int i= letters.size()-1; i>=0;i--)
		 {
			 reverseLetters.add(letters.get(i));
		 }
		 
	       int index = 0;
	        for (int i = 0; i < ch.length; i++) {
	            if (ch[i] != ' ') {
	                ch[i] = reverseLetters.get(index++);
	            }
	        }
	        
	        String str2= new String(ch);
	        System.out.println(str2); 
	}

}
