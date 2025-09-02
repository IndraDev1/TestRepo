package Practise;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class DuplicatewordsFind {

	public static void main(String[] args) {
		String str= "My name is Soumadip Soumadip Indra is";
		String words[] = str.split(" ");
		
		HashMap<String,Integer> map = new LinkedHashMap<>();
		
		for(String s : words)
		{
			map.put(s,  map.getOrDefault(s, 0)+1);
		}
		
		for(Map.Entry<String, Integer> entry : map.entrySet())
		{
			if(entry.getValue() ==1)
			{
				System.out.println(entry.getKey());
				//break;
			}
		}

	}

}
