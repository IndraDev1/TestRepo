import java.util.HashSet;
import java.util.LinkedHashSet;

public class rdemoveDuplicateMethod {
    public static void main(String[] args) {
        String input = "programming";
        String result = removeDuplicates(input);
        System.out.println("String without duplicates: " + result);
    }

    public static String removeDuplicates(String str) {
        HashSet<Character> seen = new HashSet<>();
        HashSet<Character> unique = new HashSet<>();
        String result = "";

        for (char ch : str.toCharArray()) {
            if (!seen.add(ch)) { // Adds only if not present
                unique.add(ch);// String concatenation
            }
        }
        
        for (char ch : str.toCharArray()) {
            if (!unique.contains(ch)) { // Adds only if not present
                result=result + ch + " ";// String concatenation
            }
        }
        
        return result;
    }
}
