package rahulshettyacademy.CucumberFramework;

import java.util.HashMap;

public class FirstNonrepeatingCharacterAlongWithIndex {
	public static void main(String[] args) {
		String input = "titswissfw"; // Example string
		HashMap<Character, Integer> charCountMap = new HashMap<>();
		HashMap<Character, Integer> charIndexMap = new HashMap<>();

		// Step 1: Populate the maps
		for (int i = 0; i < input.length(); i++) {
			char c = input.charAt(i);

			// Update count map
			charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);

			// Record index if encountering the character for the first time
//            if (!charIndexMap.containsKey(c)) {
//                charIndexMap.put(c, i);
//            }
      }

			// Step 2: Find the first non-repeating character
			int resultIndex = 0;
			char ch = ' ';
//        for (char c : input.toCharArray()) {
//            if (charCountMap.get(c) == 1) {
//                resultIndex = charIndexMap.get(c);
//                break;
//            }
//        }

			for (int j = 0; j < input.length(); j++) {
				if (charCountMap.get(input.charAt(j)) == 1) {
					ch = input.charAt(j);
					resultIndex = j;
					break;
				}
			}

			// Output the result


		System.out.println("Index of the first non-repeating character: " + resultIndex);
	}
}
