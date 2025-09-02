import java.util.Arrays;

public class ReverseString {
	public static void main(String[] args) {
		
		String str = "m adam ";
		str = str.replaceAll("\\s", "");
		char ch[]= str.toCharArray();
		int start= 0;
		int end= ch.length -1;
		char temp= ' ';
		while(start < end)
		{
			temp= ch[start];
			ch[start]= ch[end];
			ch[end] = temp;
			start++;
			end--;
		}
		String reversedStr = new String(ch);
        System.out.println("Reversed: " + reversedStr);
        
    	if(str.equalsIgnoreCase(reversedStr))
    	{
    		 System.out.println("pallindrome");
    	}
    	else
    	{
    		System.out.println("Not pallindrome");
    	}
	}

}
