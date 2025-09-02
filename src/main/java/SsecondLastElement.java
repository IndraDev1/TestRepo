
public class SsecondLastElement {

	public static void main(String[] args) {
	
		String a = "I am an automation tester";

				String words[] = a. split(" ");
				String result= " ";
				for(int i=0; i<words.length; i++)
				{
				 String word= words[i];
				 if(word.length()>=2)
				 {
					 word= word.substring(word.length()-2,word.length()-1);
				 }

				//word= word.substring(word.length()-2,word.length()-1);


				result= result + word;

				}
				System.out.println(result);

	}

}
