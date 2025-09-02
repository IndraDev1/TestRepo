package Practise;

public class LongestconseCharacters {

	public static void main(String[] args) {
		
		String str= "MMmy name is soummadip Indra";
		int count =1;
		int maxcount=0;
		char maxchar= str.charAt(0);
		for(int i=0; i<str.length()-1; i++)
		{
			if(str.charAt(i)== str.charAt(i+1))
			{
				count++;
			}
			else
			{
				count=1;
			}
			if(count> maxcount)
			{
				maxcount=count;
				maxchar= str.charAt(i);
			}
			
		}
		
		System.out.println(maxchar + " " + maxcount);
		

	}

}
