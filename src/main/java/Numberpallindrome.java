
public class Numberpallindrome {

	    public static void main(String[] args) {
	        int number = 121; // You can change this value
	        String original = Integer.toString(number);
	        String reversed = "";

	        for (int i = original.length() - 1; i >= 0; i--) {
	            reversed += original.charAt(i); // Appending characters in reverse
	        }

	        if (original.equals(reversed)) {
	            System.out.println("Palindrome");
	        } else {
	            System.out.println("Not a palindrome");
	        }
	    }
	}