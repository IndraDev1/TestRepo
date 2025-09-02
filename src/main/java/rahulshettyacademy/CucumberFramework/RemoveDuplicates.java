package rahulshettyacademy.CucumberFramework;
import java.util.HashSet;

public class RemoveDuplicates {
    public static void main(String[] args) {
        String input = "programming ssgdrey7i7";
        
        // Using HashSet to remove duplicates (order not preserved)
        HashSet<Character> charSet = new HashSet<>();
        String result = ""; // Start with an empty result string

        for (char c : input.toCharArray()) {
            if (charSet.add(c)) { // add returns false if character is already in the set
                result += c; // Concatenate the new character
            }
        }

        System.out.println("Original: " + input);
        System.out.println("Without duplicates: " + result);
    }
}
