package rahulshettyacademy.CucumberFramework;
import java.util.HashMap;
import java.util.Map;

public class Practise_RepeatingWords {
    public static void main(String[] args) {
        String inputString = "Mango mango mango. orange is a orange mango";

        // Normalize the string: convert to lowercase and remove punctuation
        String[] words = inputString.toLowerCase().replaceAll("[^a-zA-Z0-9\\s]", "").split("\\s+");

        // Use a HashMap to count occurrences of each word
        HashMap<String, Integer> wordCount = new HashMap<>();

        // Count the words
        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        System.out.println("Repeating words and their counts:");
        boolean hasRepeats = false;
        
        // Print repeating words
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
                hasRepeats = true;
            }
        }

        if (!hasRepeats) {
            System.out.println("No repeating words found.");
        }
    }
}