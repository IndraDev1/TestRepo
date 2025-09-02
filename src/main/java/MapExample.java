import java.util.*;

public class MapExample {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();

        map.put("apple", 5);
        map.put("banana", 5);
        map.put("orange", 2);

        System.out.println("Get: " + map.get("banana")); // 5
       // System.out.println("Contains Key 'apple'? " + map.containsKey("apple")); // true

        // Iterating using forEach
       // map.forEach((key, value) -> System.out.println(key + " => " + value));

        // Remove a key
       // map.remove("orange"); 
        System.out.println(map);
        
        System.out.println(map.containsKey("apple"));
        System.out.println(map.containsValue(5));
        System.out.println(map.size()); // 1
        map.putIfAbsent("orange", 50);
        System.out.println(map); // {Orange=30}



        // Get keys
       Set<String> keys = map.keySet();
        System.out.println("Keys: " + keys);

       // Get values
       Collection<Integer> values = map.values();
       System.out.println("Values: " + values);
       
       map.replace("orange", 40);
       System.out.println(map); // {Orange=40}
       
       for (String key : map.keySet()) {
    	    if (key.equals("apple")) {
    	        map.put("Watermelon", map.get(key)); // ✅ This is adding
    	        map.remove(key);                          // ❌ This will throw ConcurrentModificationException
    	    }
    	}
       
       System.out.println(map);
    }
}
