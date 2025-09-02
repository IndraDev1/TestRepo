package rahulshettyacademy.CucumberFramework;

import java.util.HashMap;
import java.util.Map;

public class Practise_HashMap3 {

	public static void main(String args[]) {
		String str = "Markram is a south african     cricket player        ";
		
		//HashMap<String,Integer> count = new HashMap<>();
//		String words[] = str.split("\\s+");
//		for(String word :words)
//		{
//			count.put(word, count.getOrDefault(word, 0) +1);
//		}
//		System.out.println(count);
		
		HashMap<Character,Integer> count1 = new HashMap<>();
		for(int i=0; i<str.length(); i++)
		{
			char ch= str.charAt(i);
			if (ch != ' ') {
				count1.put(ch, count1.getOrDefault(ch, 0) +1);
			}
	

		}
		int largest =0;
		char key=' ';
		for(Map.Entry<Character,Integer> entry : count1.entrySet())
		{
			if(entry.getValue()>largest)
			{
				largest=entry.getValue();
				key=entry.getKey();
				
			}
		}
		System.out.println(count1);
		System.out.println(largest);
		System.out.println(key);
		
	}

}
