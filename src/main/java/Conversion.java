 import java.util.ArrayList;
import java.util.Arrays;

public class Conversion {

	public static void main(String[] args) {
		//String to int
		
		String str= "123";
		int q = Integer.parseInt(str);
		System.out.println(q);
		
		
		//Int to String
		int a = 12345;
		String s = Integer.toString(a);
		System.out.println(s);
		
		//array to arraylist
		
		int arr[] = {1,2,3,4,5,6};
		ArrayList<Integer> list = new ArrayList<>();
		
		for(int num : arr)
		{
			list.add(num);
		}
		System.out.println(list);
		
		
		
		//ARRAYLIST TO int
		ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(1);
        list1.add(2);
        list1.add(3);
        list1.add(4);
        list1.add(5);

        // Convert ArrayList<Integer> to int[]
        int[] array = new int[list1.size()]; // Create an int array of the same size

        for (int i = 0; i < list1.size(); i++) {
            array[i] = list1.get(i); // Copy each element to the int array
        }

        // Print the int array
        for (int num : array) {
            System.out.print(num + " "); // Output: 1 2 3 4 5
        }
        //String to arraylist
        String input = "Apple Banana Cherry";

        // Split the string into an array of words
        String[] words = input.split(" ");

        // Convert the array to an ArrayList
        ArrayList<String> list2 = new ArrayList<>(Arrays.asList(words));
        //ArrayList<String> list3 = new ArrayList<>(words);
        // Print the ArrayList
        System.out.println(list2); // Output: [Apple, Banana, Cherry]
	}
	
	//arrayList to String -> toString
	

}
