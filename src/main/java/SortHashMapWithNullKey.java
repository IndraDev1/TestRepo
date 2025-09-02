import java.util.*;

public class SortHashMapWithNullKey {
    public static void main(String[] args) {
        // Original map with one null key
        Map<String, Integer> map = new HashMap<>();
        map.put("orange", 20);
        map.put(null, 50);
        map.put("banana", 30);
        map.put("apple", 10);
        Integer nullValue = null;
 
        // Step 1: Remove null key entry if exists
       
        if (map.containsKey(null)) {
            nullValue=map.get(null);
            map.remove(null);
        }
        
        
        Map<String, Integer> map1 = new TreeMap<>(map);
        System.out.println(map1);
        Map<String, Integer> map2 = new LinkedHashMap<>(map1);
        map2.put(null, nullValue);
       // map2.putAll(map1);;
        System.out.println(map2);
        

    }
}