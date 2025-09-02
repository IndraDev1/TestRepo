 public class SumDigitsInString {
    public static void main(String[] args) {
        String input = "12349AutomationTest";
        String result = "";
        int sum = 0;
        boolean foundDigit = false;

        for (char ch : input.toCharArray()) {
            if (Character.isDigit(ch)) {
                sum += ch - '0'; // Convert digit character to integer and add to sum
                foundDigit = true;
            } else {
                if (foundDigit) {
                    result += sum; // Append sum when switching back to letters
                    sum = 0; // Reset sum
                    foundDigit = false;
                }
                result += ch; // Append non-digit characters
            }
        }

        // If the input ends with numbers, add the sum at the end
        if (foundDigit) {
            result += sum;
        }

        System.out.println("Output: " + result);
    }
}