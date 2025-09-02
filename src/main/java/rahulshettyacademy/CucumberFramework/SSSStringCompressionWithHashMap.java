package rahulshettyacademy.CucumberFramework;

import java.util.HashMap;

public class SSSStringCompressionWithHashMap {
	    public static void main(String[] args) {
	        String input = "aaabbbaccccfwwwdddretya";
	        String output = "";
	        int n = input.length();
	        
	        for (int i = 0; i < n; i++) {
	            char current = input.charAt(i);
	            int count = 1;

	            // Count consecutive duplicates
	            while (i + 1 < n && input.charAt(i + 1) == current) {
	                count++;
	                i++;
	            }

	            // Append the character
	            output += current;

	            // Append the count only if greater than 1
	            if (count > 1) {
	                output += count;
	            }
	        }

	        System.out.println(output);
	    }
	}