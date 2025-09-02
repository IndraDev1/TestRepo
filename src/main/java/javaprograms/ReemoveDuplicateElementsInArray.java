package javaprograms;

import java.util.Arrays;
import java.util.HashMap;

public class ReemoveDuplicateElementsInArray {
	public static void main(String[] args) {

		int arr[] = { 10, 20, 30, 40, 50, 20, 10, 30, 100 };

		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
		int count = 0;

		for (int num : arr) {
			map.put(num, map.getOrDefault(num, 0) + 1);
		}

		for (int num : arr)

		{
			if (map.get(num) == 1)

			{
				
				count++;
			}

		}
      
		
		int newArr[] = new int[count];
		int index=0;
		for (int num : arr)

		{
			if (map.get(num) == 1)

			{
				newArr[index++] = num;
			}

		}
		


			System.out.println(Arrays.toString(newArr));
		

	}

}
