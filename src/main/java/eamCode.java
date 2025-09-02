import java.util.LinkedHashSet;
import java.util.Set;

public class eamCode {
	    public static void main(String[] args) {
	        String input = "ram, ram, peter,john, ram";

	        // Split the input into an array (trim spaces)
	        String[] names = input.split(",");

	        // Use LinkedHashSet to maintain order and remove duplicates
	        Set<String> uniqueNames = new LinkedHashSet<>();
	        for (String name : names) {
	            uniqueNames.add(name.trim());
	        }

	        // Join the elements into a single string
	        String result = "";
	        int count = 0;
	        System.out.print("{");
	        for (String name : uniqueNames) {
	            if (count == 0) {
	                result = result + name;
	            } else {
	                result = result + "," + name;
	            }
	            count++;
	        }
	        System.out.print(result);
	        System.out.print("}");
	    }
	}
