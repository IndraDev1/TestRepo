package rahulshettyacademy.CucumberFramework;

public class Practise_String2 {

	public static void main(String args[]) {
		String str = "Markram is a south african cricket player ";
		String result = "";
		String words[] = str.split(" ");
		int count = words.length;
		System.out.println(count);

		for (int i = 0; i < words.length; i++) {
			String reverseWord = "";
			String word = words[i];
			if (i % 2 == 0) {

				for (int j = word.length() - 1; j >= 0; j--) {
					reverseWord = reverseWord + word.charAt(j);
				}
				result = result + reverseWord + " ";;
			} else

			{
				result = result + word + " ";;
			}
			//result=result + " ";


		}
		System.out.println(result);
	}

}
