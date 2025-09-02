package javaprograms;

import java.util.Arrays;

public class reverseDigits {
    public static void main(String[] args) {
    	
    	 int num = 1234;
    	 
    	 String str = Integer.toString(num);
    	 
    	 int arr[]= new int[str.length()];
    	 
    	 for(int i=0; i < str.length();i++)
    	 {
    		 arr[i] = str.charAt(i) - '0';
    	 }
    	 
    	 System.out.println(Arrays.toString(arr));
    	 //int arr[] = { 1,2,3,4};
    	 int temp=0;
    	 
    	 for(int i=0; i<arr.length;i++)
    	 {
    		 
    			 temp =arr[i];
    			 arr[i] =arr[arr.length-1];
    			 arr[arr.length-1]=temp;
    			 break;

    	 }
    	 
//    	 for(int num1:arr)
//    	 {
//    		 System.out.println(num1 + " ");
//    	 }
    	 //System.out.println(Arrays.toString(arr));
    	 
    	 int number=0;
    	 
    	 for(int i : arr)
    	 {
    		 number= number*10 + i;
    	 }
    	 
    	 System.out.println(number);
    }

}
