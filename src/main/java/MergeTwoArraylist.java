import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeTwoArraylist {

	public static void main(String[] args) {
		List<String> list1 = Arrays.asList("a", "b", "c");
		List<String> list2 = Arrays.asList("1", "2", "3");
		List<String> list3 = new ArrayList<>();
		
		list3.add("soumadip");

		List<String> mergedList = new ArrayList<>();

		int size = (list1.size() + list2.size());

		for (int i = 0; i < size; i++) {
			if (i < list1.size())
				mergedList.add(list1.get(i));
			if (i < list2.size())
				mergedList.add(list2.get(i));
		}

		System.out.println(mergedList);
		System.out.println(list3);// Output: [a, 1, b, 2, c, 3]
	}

}
