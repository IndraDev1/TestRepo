package utils;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class CSVReader {

	static String csvFilePath = System.getProperty("user.dir")+"//src//test//resources//CustomerAPItestData1.csv"; // Path to the CSV file



    public static Map<String, Object> readTestData(String testCaseName, String sheetName) {
        Map<String, Object> testData = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(csvFilePath))) {
            String line;
            String[] headers = null;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(","); // Assuming comma-separated values

                // Read the header only once
                if (headers == null) {
                    headers = data;
                    continue;
                }

                // Check if this row matches the test case name and sheet name
                if (data[0].equals(testCaseName) && data[1].equals(sheetName)) {
                    for (int i = 0; i < headers.length; i++) {
                        String key = headers[i];
                        String value = data[i];
                        
                        // Handle nested arrays like "wallet[0].fieldName"
                        if (key.matches(".*\\[\\d+\\].*")) {
                            String baseKey = key.substring(0, key.indexOf('[')); // Get "wallet" from "wallet[0].fieldName"
                            int index = Integer.parseInt(key.substring(key.indexOf('[') + 1, key.indexOf(']'))); // Get index

                            if (!testData.containsKey(baseKey)) {
                                testData.put(baseKey, new ArrayList<Map<String, Object>>());
                            }

                            List<Map<String, Object>> nestedArray = (List<Map<String, Object>>) testData.get(baseKey);

                            // Ensure the nested array is large enough to hold the current index
                            while (nestedArray.size() <= index) {
                                nestedArray.add(new HashMap<>());
                            }

                            String fieldName = key.substring(key.indexOf('.') + 1); // Get "fieldName" from "wallet[0].fieldName"
                            nestedArray.get(index).put(fieldName, value);
                        } else {
                            testData.put(key, value);
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return testData;
    }
}
