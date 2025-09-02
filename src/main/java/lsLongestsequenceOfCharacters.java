
public class lsLongestsequenceOfCharacters {
    public static void main(String[] args) {
        String str = "aaabbc "; // Example input

        if (str == null || str.isEmpty()) {
            System.out.println("Empty String");
            return;
        }

        char maxChar = str.charAt(0);
        int maxCount = 0, count = 1;

        for (int i = 0; i < str.length()-1; i++) { 
        	if(str.charAt(i)!= ' ')
        	{
        		 if (str.charAt(i) == str.charAt(i + 1)) {
                     count++;  // Increment count if consecutive characters match
                 } else {
                     count = 1;  // Reset count for a new character
                 }

                 if (count > maxCount) {
                     maxCount = count;
                     maxChar = str.charAt(i);
                 }
             }
        	}
           

//        // Final check for last sequence
//        if (currentLength > maxLength) {
//            maxLength = currentLength;
//            maxChar = str.charAt(str.length() - 1);
//        }

        System.out.println("Longest repeating character: " + maxChar + " (Length: " + maxCount + ")");
    }
}
