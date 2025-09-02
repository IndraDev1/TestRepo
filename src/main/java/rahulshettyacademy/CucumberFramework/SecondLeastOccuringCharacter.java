package rahulshettyacademy.CucumberFramework;

import java.util.HashMap;
import java.util.Map;

public class SecondLeastOccuringCharacter {

	public static void main(String[] args) {

		String str = "abbcccdddd";

		Map<Character, Integer> map = new HashMap<>();

		for (char ch : str.toCharArray()) {
			if (ch != ' ') {
				map.put(ch, map.getOrDefault(ch, 0) + 1);
			}

		}
		int minCount = Integer.MAX_VALUE;
        int secondMinCount = Integer.MAX_VALUE;
        char minChar = ' ';
        char secondMinChar = ' ';
		for(Map.Entry<Character, Integer> entry : map.entrySet())
		{
			int count = entry.getValue();
			char character = entry.getKey();
			
			if(count <minCount)
			{
				secondMinCount= minCount;
				secondMinChar=minChar;
				minCount=count;
				minChar=character;
				
			}
			else if (count < secondMinCount && count != minCount)
			{
				secondMinCount=count;
				secondMinChar =character;
			}
		}
		
		System.out.println(secondMinCount);
		System.out.println(secondMinChar);

	}
}
