 package rahulshettyacademy.CucumberFramework;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CharacterFrequencyCounter {
    public static void main(String[] args) {
        // Input from user
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = "My name is soumadip Indra";
        input.toLowerCase();
        scanner.close();

        // Create a HashMap to store character frequencies
        Map<Character, Integer> charCountMap = new HashMap<>();

        // Loop through each character in the string
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
             if(ch == ' ')
             {
            	 continue;
             }
            
            // Update the count in the map
            charCountMap.put(ch, charCountMap.getOrDefault(ch, 0) + 1);
        }
        	boolean repeatchars= false;
        // Output the frequency of each character
        System.out.println("Character Frequencies:");
        for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
        	
        	if(entry.getValue() > 1) 
        	{
        		 System.out.println("'" + entry.getKey() + "' appears " + entry.getValue() + " times.");
        		 repeatchars= true;
        	}
           
        }
    }
}
