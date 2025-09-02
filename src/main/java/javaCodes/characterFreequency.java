package javaCodes;

public class characterFreequency {

    public static void main(String[] args) {
        
        String str = " Myyyy naadwfmerrrrrrrrrrrr rrrr ossff ssssssssssssss";
        int count = 1;
        char maxchar = ' ';
        int maxcount = 0;

        for (int i = 0; i < str.length() -1; i++) {
            // Ignore space comparison
            if (str.charAt(i) == ' ') {
                count = 1;  // reset count if space
                continue;   // skip this iteration
            }

            if (str.charAt(i) == str.charAt(i + 1) && str.charAt(i + 1) != ' ') {
                count++;
            } else {
                count = 1;
            }

            if (count > maxcount) {
                maxchar = str.charAt(i);
                maxcount = count;
            }
        }

        System.out.println("Character: " + maxchar);
        System.out.println("Max Count: " + maxcount);
    }
}
