
public class infosys4 {

	public static void main(String[] args) {
		 int num= 9876;
		 
		 String str= Integer.toString(num);
		 
		 String first= str.substring(0,1);
		 String middle = str.substring(1,str.length()-1);
		 String last= str.substring(str.length()-1);
		 
		 String reverse= last + middle + first;
		 
		 int number= Integer.parseInt(reverse);
		 System.out.println(number); 

	}

}
