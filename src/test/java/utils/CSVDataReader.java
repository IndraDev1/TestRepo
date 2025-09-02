package utils;

import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

import com.opencsv.CSVReader;

public class CSVDataReader {
	
	   public static Map<String, String> getTestData(String testcaseId) {
	        String csvFile = System.getProperty("user.dir")+"//src//test//resources//CustomerAutomation.csv"; // Path to the CSV file
	        Map<String, String> testData = new HashMap<>();
	        try (CSVReader reader = new CSVReader(new FileReader(csvFile))) {
	            String[] header = reader.readNext();
	            String[] data;
	            while ((data = reader.readNext()) != null) {
	                if (data[0].equals(testcaseId)) {
	                    for (int i = 0; i < header.length; i++) {
	                        testData.put(header[i], data[i]);
	                    }
	                    break;
	                }
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return testData;
	    }

}
