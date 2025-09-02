package utils;

import java.util.Random;

public class DataGenerator {
	
	 public static String generateCustomerName() {
	        String firstName = "CUSTOMER";  
	        String lastNamePrefix = "LAST";  
	        String space = " ";              
	        int numberLength = 5;            
	        
	        Random random = new Random();
	        StringBuilder sb = new StringBuilder();
	        
	        for (int i = 0; i < numberLength; i++) {
	            sb.append(random.nextInt(10));  
	        }
	        
	        String lastName = lastNamePrefix + sb.toString();
	        
	        // Combine to form the full name
	        return firstName + space + lastName;  // 18 characters
	    }
    
    public static String generateCustomerId() {
        String prefix = "CUST";
        int length = 8; 
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < length; i++) {
            sb.append(characters.charAt(random.nextInt(characters.length())));
        }

        return prefix + sb.toString();
    }

}
