import java.util.*;

public class reverseSentencePreserveSpaces {
    public static void main(String[] args) {
        String input = "I  love  Java";
        char[] inputArr = input.toCharArray();
        List<Character> letters = new ArrayList<>();

        // Step 1: Extract all non-space characters
        for (char c : inputArr) {
            if (c != ' ') {
                letters.add(c);
            }
        }

        // Step 2: Reverse the characters
      //  Collections.reverse(letters);
        List<Character> reverse = new ArrayList<>();
        
        for(int i=letters.size()-1;i>=0;i--)
        {
        	reverse.add(letters.get(i));
        }
        

        // Step 3: Fill characters back into the input array, skipping spaces
        int index = 0;
        for (int i = 0; i < inputArr.length; i++) {
            if (inputArr[i] != ' ') {
                inputArr[i] = reverse.get(index++);
            }
        }

        // Step 4: Print the result
        System.out.println("Original : " + input);
        System.out.println("Reversed : " + new String(inputArr));
    }
}
