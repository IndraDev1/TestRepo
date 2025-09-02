package javaCodes;

public class PallindromeWords {

	public static void main(String[] args) {
		String str ="level is not levelling markram";
		String words[]= str.split(" ");
		int count =0;
		
		for(int i=0; i< words.length; i++)
		{
			String word = words[i];
			String revWord="";
			
			for( int j=word.length()-1; j>=0; j--)
			{
				revWord =revWord + word.charAt(j);
			}
			
			if(word.equals(revWord))
			{
				System.out.println("pallindrome word: " + word );
				count++;
			}
		}
		System.out.println("Count Pallindrome: " + count);

	}

}
