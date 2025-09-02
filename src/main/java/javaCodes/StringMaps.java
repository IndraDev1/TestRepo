package javaCodes;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class StringMaps {
	
	public static void main(String[] args) {
		
		String str= "My name is Soumadip Indra and my name is not Chandler";
		String words[]= str.split(" ");
		ConcurrentHashMap<String,Integer> map = new ConcurrentHashMap<>();
		
		for(int i=0; i< words.length;i++)
		{
			map.put(words[i], map.getOrDefault(words[i], 0)+ 1);
			
		}
		
		for(Map.Entry<String,Integer> entry : map.entrySet())
		{
			if(entry.getValue()>=2)
			System.out.println(entry.getKey() + " " + entry.getValue());
		}
		
		for(String s : map.keySet())
		{
			if(s.equals("Soumadip"))
			{

				map.put("Soumya", map.get(s));
				map.remove(s);
				
			}
		}
		System.out.println(map);
		
	}

}
