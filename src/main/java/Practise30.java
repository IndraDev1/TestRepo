import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Practise30 {

	public static void main(String[] args) {
		String str= "My name is is Soumadip";
		String words[] = str.split(" ");
		
		Map<String,Integer> map = new LinkedHashMap<>();
		
		for(String word : words)
		{
			map.put(word, map.getOrDefault(word, 0)+1);
		}
		
		int maxcount=0;
		String max= " ";
		String result=" ";
		
		for(Map.Entry<String,Integer> entry : map.entrySet())
		{
			if(entry.getValue()==1)
			{
				
				System.out.println(entry.getKey() + " " + entry.getValue());
				break;
			}
			//maxcount= entry.getValue();
			//max= entry.getKey();
			//result= result + entry.getKey()  + entry.getValue();
//				
//			}
			 
			
		}
		 //System.out.println(result);

	}

}
