package rahulshettyacademy.CucumberFramework;

import java.util.HashMap;

import java.util.HashMap;

public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        String s = "aaaaatyyyyteewwwhhrrxhf";
        
        HashMap<Character, Integer> characterCountMap = new HashMap<>();
        
        // Count frequency of each character in the string
        for (char c : s.toCharArray()) {
            characterCountMap.put(c, characterCountMap.getOrDefault(c, 0) + 1);
        }
        
        // Find the first character with a count of 1
        char firstNonRepeatingChar = '\0';  // default value if no non-repeating character found
        for (int i = 0; i < s.length(); i++) {
            if (characterCountMap.get(s.charAt(i)) == 1) {
                firstNonRepeatingChar = s.charAt(i);
                break;
            }
        }
        
        System.out.println("First non-repeating character: " + (firstNonRepeatingChar == '\0' ? "None" : firstNonRepeatingChar));
    }
}


