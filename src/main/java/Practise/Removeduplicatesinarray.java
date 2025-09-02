package Practise;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class Removeduplicatesinarray {

	public static void main(String[] args) {
		
		
		int arr[] = {1,2,3,4,5,6,5,4,3,2,1};
		int arr1[] = new int[arr.length];
		List<Integer> list = new ArrayList<>();
		int index=0;
		
		HashSet<Integer> set = new HashSet<>();
		HashSet<Integer> set1 = new HashSet<>();
		
		for(int i :arr)
		{
			if(!set.add(i))
			{
				set1.add(i);
			}
		}
		
		System.out.println(set1);
		
	
		for(int i :arr)
		{
			if(!set1.contains(i))
			{
				list.add(i);
			}
		}
		System.out.println(list);

	}

}
