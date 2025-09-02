package rahulshettyacademy.CucumberFramework;

public class dfemoveNumbers {
    public static void main(String[] args) {
        String input = "Hello123World456";
        String result = input.replaceAll("[a-zA-Z]", ""); 
        System.out.println("String without numbers: " + result);
    }
}
