package rahulshettyacademy.CucumberFramework;

public class SwapStrings {
    public static void main(String[] args) {
        String str1 = "Hello dhtytl ei5o6";
        String str2 = "World ageut fshyrjk";

        System.out.println("Before swapping:");
        System.out.println("str1 = " + str1);
        System.out.println("str2 = " + str2);

        // Swapping the strings
        String temp = str1; // Use a temporary variable to hold the value of str1
        str1 = str2;        // Assign the value of str2 to str1
        str2 = temp;       // Assign the value of temp (original str1) to str2

        System.out.println("After swapping:");
        System.out.println("str1 = " + str1);
        System.out.println("str2 = " + str2);
    }
}
