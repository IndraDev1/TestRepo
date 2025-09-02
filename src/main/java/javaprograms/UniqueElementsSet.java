package javaprograms;

import java.util.HashSet;

public class UniqueElementsSet {

	public static void main(String[] args) {
		int[] arr = {4, 5, 6, 4, 2, 5, 7, 8, 2};

        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int num : arr) {
            if (!set.add(num)) {
                // If adding fails, it's a duplicate
                duplicates.add(num);
            }
        }

        // Remove all duplicates from the set, so it contains only unique elements
       // set.removeAll(duplicates);
        
        for(int i : arr)
        	
        	if(!duplicates.contains(i))
        	{
        		System.out.println(i);
        	}
        		

//        System.out.println("Unique elements:");
//        for (int num : set) {
//            System.out.println(num);
//        }

	}

}
