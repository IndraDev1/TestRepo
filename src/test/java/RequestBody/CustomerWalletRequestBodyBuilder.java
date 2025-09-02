package RequestBody;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CustomerWalletRequestBodyBuilder {

    public static Map<String, Object> constructRequestBody(Map<String, Object> testData) {
        Map<String, Object> requestBody = new HashMap<>();

        // Add customerId and customerName directly
        requestBody.put("customerId", getValue(testData, "customerId"));
        requestBody.put("customerName", getValue(testData, "customerName"));

        // Handle the wallet array
        if (testData.containsKey("wallet")) {
            List<Map<String, Object>> walletList = (List<Map<String, Object>>) testData.get("wallet");
            requestBody.put("wallet", walletList);
        }
        System.out.println(requestBody);
        return requestBody;
    }

    private static Object getValue(Map<String, Object> testData, String key) {
        // Retrieve the value from testData, handling null cases
        return testData.getOrDefault(key, null);
    }
}
