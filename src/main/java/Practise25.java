import java.util.*;

public class Practise25 {

	public static void main(String[] args) {

		int arr[] = { 1, 2, 2, 3, 4, 5, 5, 5, 6, 7, 8, 9, 8, 0 };

		HashSet<Integer> set = new HashSet<>();
		HashSet<Integer> result = new HashSet<>();
		HashSet<Integer> unique = new HashSet<>();

		for (int i : arr) {
			if (!set.add(i)) {
				result.add(i);
			}
			
		}
		System.out.print(result);
		for (int i : arr) {

			if (!result.contains(i)) {
				System.out.print( i + " ");
			}
		}
		
		for(int i: arr)
		{
			unique.add(i);
		}
		System.out.print(unique);
	}

}
