
public class practise23 {

	public static void main(String[] args) {
		
        
        String str = "My name is Souamdip Indra";
        
        // Convert to character array because String is immutable
        char[] chars = str.toCharArray();

        int start = 0;
        int end = chars.length - 1;
        char temp;

        while (start < end) {
            // Swap characters
            temp = chars[start];
            chars[start] = chars[end];
            chars[end] = temp;

            start++;
            end--;
        }

        // Convert back to String
        String reversedStr = new String(chars);
        System.out.println("Reversed: " + reversedStr);
    }
}
