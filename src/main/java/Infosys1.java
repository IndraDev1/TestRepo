import java.util.HashMap;
import java.util.Map;

public class Infosys1 {

	public static void main(String[] args) {
		
		String str= "soumadip Indra";
		String str1 = str.toLowerCase();
		int value=0;
		
		Map<Character,Integer> map = new HashMap<>();
		
		for(int i=0; i< str1.length(); i++)
		{
			char ch = str1.charAt(i);
			
			map.put(ch,  map.getOrDefault(ch, 0)+1);
		}
		
		//value = map.getOrDefault('i', 0);
		//System.out.println(value);
		int maxcount =0;
		char maxchar=' ';
		for(Map.Entry<Character, Integer> entry : map.entrySet())
		{
			if(entry.getValue()> maxcount)
			{
				maxcount= entry.getValue();
				maxchar= entry.getKey();
			}
		}
		
		System.out.println(maxcount + " " +maxchar);
	}

}
