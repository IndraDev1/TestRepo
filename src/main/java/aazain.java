
public class aazain {
    public static void main(String[] args) {
        String input = "I Love Java";
        String[] words = input.split(" ");

        String result = "";
        for (int i = words.length - 1; i >= 0; i--) {
            result += words[i] + " ";
//            if (i != 0) {
//                result += " ";
//            }
        }

        System.out.println("Reversed: " + result);
        
        
        
        int number =43567;
        
        String str= Integer.toString(number);
        char ch[] =str.toCharArray();
        char temp;
        
        char[] chars = str.toCharArray();
        temp = chars[0];
        chars[0] = chars[chars.length - 1];
        chars[chars.length - 1] = temp;
        
        
        String first= str.substring(0,1);
        String last= str.substring(str.length()-1);
        String middle= str.substring(1,str.length()-1);

        // Convert back to string, then to integer
        
        String swappedStr2 = last + middle + first;
        String swappedStr = new String(chars);
        int swappedNumber = Integer.parseInt(swappedStr);
        int swappedNumber2 = Integer.parseInt(swappedStr2);

        System.out.println("Original Number: " + number);
        System.out.println("Swapped Number : " + swappedNumber2);
    }
}
