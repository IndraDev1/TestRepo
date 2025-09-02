package javaprograms;

public class DeletelementInAnArray {

	
	 public static void main(String[] args) {
	 
		 int arr[] = { 1,2,3,4,5,6};
		 
		 int element =6;
		 int pos = 0;
		 
		 for(int i= 0; i< arr.length; i++)
		 {
			 if(arr[i] == element)
			 {
				 pos= i;
				 break;
			 }
		 }
		 
		 for(int i= pos;i<arr.length-1; i++)
		 {
			 arr[i]= arr[i+1];
		 }
		 
		 for(int i= 0;i<arr.length-1; i++)
		 {
			 System.out.println(arr[i] + " ");
		 }
	 
	 }
}
