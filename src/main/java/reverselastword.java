
public class reverselastword {
	
	    public static void main(String[] args) {
	        String sentence = "My name is so and so";

	        String[] words = sentence.split(" ");
	        String lastWord = words[words.length - 1];

	        String reversedLastWord = "";
	        for (int i = lastWord.length() - 1; i >= 0; i--) {
	            reversedLastWord = reversedLastWord + lastWord.charAt(i);
	        }

	        words[words.length - 1] = reversedLastWord;

	        String result = "";
	        
	        for(String word : words)
	        {
	        	System.out.print(word + " ");
	        }
	        
	    }
	}


