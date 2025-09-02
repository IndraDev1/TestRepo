import java.util.*;

public class Practise24 {

	public static void main(String[] args) {
		
		
		 String str = "My name is is Souamdip Indra";
		 String s[]= str.split(" ");
		 
		 Map<String,Integer> map = new HashMap<>();
		
		 
		 for(String a :s)
		 {


				 map.put(a, map.getOrDefault(a, 0)+1);


		 }
		 
		 for(Map.Entry<String,Integer> entry : map.entrySet())
		 {
			 
			 if(entry.getKey().equals("My"))
			 {
				 System.out.println(entry.getKey() + "  " + entry.getValue());
		 }
			
		 }
		 
		 
		 
		 

	}

}
