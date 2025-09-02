package javaprograms;

import java.util.HashMap;
import java.util.Map;

public class CharacterCountInString {
	
	public static void main(String args[]) {
		
		String original= "My name is Soumadip Indra is IS  ";
		String str= original.toLowerCase().trim();
		
		String words[] = str.split(" ");
		HashMap<Character,Integer> count = new HashMap<>();
		HashMap<String,Integer> count1 = new HashMap<>();
//		
//		for(int i= 0; i< str.length(); i++)
//		{
//			char ch = str.charAt(i);
//			
//			if(ch != ' ')
//			{
//				count.put(ch, count.getOrDefault(ch,0) + 1);
//			}
//			
//			
//		}
		
		for(String word : words)
		{
			count1.put(word, count1.getOrDefault(word,0) + 1);
		}
		for(Map.Entry<String,Integer> entry : count1.entrySet())
		{
			System.out.println(entry.getKey() + " : " + entry.getValue());
			//System.out.println(" ");
		}
		
	}

}
