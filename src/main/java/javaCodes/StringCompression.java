package javaCodes;

public class StringCompression {

	public static void main(String[] args) {
		
		String str ="aaaasdfrrrrrrtyuuyyynnnlpi";
		String result="";
		
		for(int i=0; i< str.length(); i++)
		{
			char current = str.charAt(i);
			int count=1;
			
			while(i + 1 < str.length() && str.charAt(i+1)== current)
			{
				i++;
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
