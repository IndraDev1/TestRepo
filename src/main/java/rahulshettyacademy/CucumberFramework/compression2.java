package rahulshettyacademy.CucumberFramework;

public class compression2 {
	
    public static void main(String[] args) {
        String input = "aaabbbaccccfwwwdddretya";
    	int count=1;
    	String result =" ";
        for(int i=0; i<input.length()-1;i++)
        {
        	char current = input.charAt(i);

        	if(current == input.charAt(i +1))
        	{
        		count++;
        	}
        	
        	result= result + current;
        	
        	if(count>1)
        	{
        		result= result + count;
        	}
        }
        System.out.println(result);
        
    }

}
