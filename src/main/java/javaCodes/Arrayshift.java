package javaCodes;

public class Arrayshift {
	
	public static void main(String[] args) {
		
		int number =1567;
		String str = Integer.toString(number);
		
		String first = str.substring(0,1);
		String middle= str.substring(1,str.length()-1);
		String last= str.substring(str.length()-1);
		
		String result= last + middle + first;
		
		System.out.println(result);
		
		
		
	}

}
