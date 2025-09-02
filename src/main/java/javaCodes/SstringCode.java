package javaCodes;

public class SstringCode {
	public static void main(String[] args) {
		
		String str= "My name is     2135 Anthony3546 Gonzalwis";
		
		StringBuffer buff = new StringBuffer(str);
		buff.reverse();
		System.out.println(buff);
		
		
		
		String alpha = str.replaceAll("[0-9\\s]", "");
		String digits = str.replaceAll("[a-zA-Z\\s]", "");
		System.out.println(alpha);
		System.out.println(digits);
		int d=0;
		int sum=0;
		String result = "";
		for(int i=0; i < str.length(); i++)
		{
			if(Character.isDigit(str.charAt(i)))
			{
				sum= sum + Character.getNumericValue(str.charAt(i));
			}
		}
		
		result= sum + str.replaceAll("[0-9]","").replaceAll("\\s+", " ");
		
		System.out.println(result);
		
		
		
	}

}
