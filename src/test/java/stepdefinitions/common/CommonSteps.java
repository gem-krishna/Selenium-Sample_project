package stepdefinitions.common;

import io.cucumber.java.en.Given;
import io.cucumber.datatable.DataTable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CommonSteps {

    // Global map to store test data accessible across all step definitions
    public static Map<String, String> testData = new HashMap<>();

    @Given("I setup test data")
    public void iSetupTestData(DataTable dataTable) {
        // Get all rows from the DataTable
        List<List<String>> rows = dataTable.asLists(String.class);

        // Iterate through each row and store key-value pairs in the global map
        for (List<String> row : rows) {
            // Skip empty rows or rows with empty keys
            if (row.size() >= 2 && row.get(0) != null && !row.get(0).trim().isEmpty()) {
                String key = row.get(0).trim();
                String value = row.get(1).trim();
                if (value.matches("Random Number:\\d+")) {
                    int length = Integer.parseInt(value.split(":")[1]);
                    String randomValue = java.util.UUID.randomUUID().toString().replaceAll("[^a-zA-Z0-9]", "").substring(0, length);
                    testData.put(key, randomValue);
                } else if(value.matches("Random Email")) {
                    String randomEmail = "user_" + java.util.UUID.randomUUID().toString().replaceAll("[^a-zA-Z0-9]", "").substring(0, 8) + "@example.com";
                    testData.put(key, randomEmail);
                } else {
                    testData.put(key, value);
                }
                System.out.println("Stored test data: " + key + " = " + value);
            }
        }
    }

    // Helper method to get test data by key
    public static String getTestData(String key) {
        return testData.get(key);
    }

    // Helper method to clear test data (useful for cleanup)
    public static void clearTestData() {
        testData.clear();
    }
}
