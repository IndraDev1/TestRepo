package javaCodes;

public class ArrayTraverse {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int newArr[] = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        int pos= 2;
        for(int i=0; i<pos ;i++ )
        {
        	newArr[i]= arr[i];
        }
        newArr[pos]= 25;
        
        for(int i=pos; i< arr.length;i++)
        {
        	newArr[i+1] =arr[i];
        }
        for (int i = 0; i < newArr.length; i++) {
            System.out.println(newArr[i]);
        }
        
        
         
         
    }
}

