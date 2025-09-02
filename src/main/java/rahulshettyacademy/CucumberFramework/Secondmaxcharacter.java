package rahulshettyacademy.CucumberFramework;

import java.util.HashMap;
import java.util.Map;

public class Secondmaxcharacter {
    public static void main(String[] args) {
        String input = "hello world";
        HashMap<Character, Integer> charCountMap = new HashMap<>();
        
        // Count the frequency of each character in the string
        for (char c : input.toCharArray()) {
            charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
        }

        // Variables to track the maximum and second maximum frequencies
        char maxChar = ' ';
        char secondMaxChar = ' ';
        int maxCount = 0;
        int secondMaxCount = 0;

        // Iterate through the map to find the maximum and second maximum frequencies
        for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
            int count = entry.getValue();
            char character = entry.getKey();
            
            if (count > maxCount) {
                secondMaxCount = maxCount;       // Previous max becomes second max
                secondMaxChar = maxChar;
                maxCount = count;               // Update max count and char
                maxChar = character;
            } 
            else if (count > secondMaxCount && count != maxCount) {
                secondMaxCount = count;
                secondMaxChar = character;
            }
        }

        System.out.println("Character with the second most occurrences: " + secondMaxChar);
        System.out.println("Occurrences: " + secondMaxCount);
    }
}
