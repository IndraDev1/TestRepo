
public class aInfosys2 {

	public static void main(String[] args) {
		 String temp= "level  ";
		 String str =temp.toLowerCase().replaceAll(" ", "").trim();
		 String result= "";
		 for(int i= str.length()-1; i>=0; i--)
		 {
			 result= result + str.charAt(i);
		 }
		 
		 if(result.equals(str))
		 {
			 System.out.println("pallindrome");
		 }
		 else
		 {
			 System.out.println("Not Pallindrome"); 
		 }

	}

}
