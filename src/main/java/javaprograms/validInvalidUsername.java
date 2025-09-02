package javaprograms;

public class validInvalidUsername {
    public static void main(String[] args) {
        String[] usernames = {"Student123", "John_Doe", "Alice99", "User@123", "ValidUser", "12345", "Invalid User","Alice99"};
        String[] savedUsernames = new String[usernames.length]; 
        int count = 0;

        for (String username : usernames) {
            boolean isValid = true;

            // Check for alphanumeric characters only
            for (char ch : username.toCharArray()) {
                if (!Character.isLetterOrDigit(ch)) {
                    isValid = false;
                    break;
                }
            }

            // Check for duplicates
            for (int i = 0; i < savedUsernames.length; i++) {
                if (savedUsernames[i] != null && savedUsernames[i].equals(username)) {
                    isValid = false;
                    break;
                }
            }

            // Print result
            if (isValid) {
                System.out.println(username + " -> Valid");
                savedUsernames[count++] = username;  // Store valid usernames
            } else {
                System.out.println(username + " -> Invalid");
            }
        }
    }
}

