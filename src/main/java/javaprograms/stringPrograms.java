package javaprograms;

import java.util.HashMap;
import java.util.Map;

public class stringPrograms {

	
	public static void main(String args[]) {
		
	String str= "AAFEAGHTatrw24326574869";
	String str1= str.toLowerCase();
	String result = str.replaceAll("[0-9]","");
	String result1 = str.replaceAll("[a-zA-Z]","");
	System.out.println(result);
	System.out.println(result1);
	int count=0;
	HashMap<Character,Integer> map = new HashMap<>();
	for(int i=0 ;i< str1.length(); i++)
	{
		char ch =str1.charAt(i);
		if(ch== 'a' || ch== 'e')
		{
			map.put(ch, map.getOrDefault(ch, 0)+1);
		}
	}
	for(Map.Entry<Character,Integer> entry : map.entrySet())
	{
		System.out.println(entry.getKey() + " : " + entry.getValue());
		//System.out.println(" ");
	}
	//System.out.println(count);
	
	}
}
