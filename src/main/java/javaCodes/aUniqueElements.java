package javaCodes;

import java.util.HashSet;

public class aUniqueElements {
	public static void main(String[] args) {
		
		int arr[] = { 1,2,3,4,5,1,2,3,4,6,8,9};
		
		HashSet<Integer> set = new HashSet<>();
		HashSet<Integer> unset = new HashSet<>();
		HashSet<Integer> a = new HashSet<>();
		
		for(int i=0; i< arr.length; i++)
		{
			set.add(arr[i]);
		}
		
		System.out.println(set);
		
		for(int i=0; i< arr.length; i++)
		{
			if(!a.add(arr[i]))
			{
				unset.add(arr[i]);
			}
		}
		
		System.out.println(unset);
		
		for(int i=0; i< arr.length; i++)
		{
			if(!unset.contains(arr[i]))
			{
				System.out.println("One" + arr[i]);
			}
		}
			
		
		
			
	}

}
