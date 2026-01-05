package stepdefinitions.api;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import stepdefinitions.common.CommonSteps;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.Assert.assertEquals;

public class ApiStepDefinitions {

    private RequestSpecification request;
    private Response response;
    private Map<String, Object> requestParams;

    public ApiStepDefinitions() {
        RestAssured.baseURI = "";
        requestParams = new HashMap<>();
    }

    @Given("I set api params as")
    public void iSetApiParamsAs(io.cucumber.datatable.DataTable dataTable) {
        // Convert DataTable to Map
        Map<String, String> params = dataTable.asMap(String.class, String.class);
        requestParams.clear();

        // Resolve values from test data map
        for (Map.Entry<String, String> entry : params.entrySet()) {
            String key = entry.getKey();
            String valueKey = entry.getValue();

            // Get the actual value from test data map
            String actualValue = CommonSteps.getTestData(valueKey);
            if (actualValue == null) {
                // If not found in test data, use the value as-is (for backwards compatibility)
                actualValue = valueKey;
            }

            requestParams.put(key, actualValue);
        }
    }

    @And("I make api call to {string} with method {string}")
    public void iMakeApiCallToWithMethod(String urlKey, String method) {
        // Get the actual URL from test data map
        String url = CommonSteps.getTestData(urlKey);
        if (url == null) {
            // If not found in test data, use the value as-is (for backwards compatibility)
            url = urlKey;
        }

        request = given()
                .contentType("application/json")
                .accept("application/json")
                .log().all();

        // Add request body if params exist
        if (!requestParams.isEmpty()) {
            request.body(requestParams);
        }

        // Make the API call based on the method
        switch (method.toUpperCase()) {
            case "GET":
                response = request.when().get(url);
                break;
            case "POST":
                response = request.when().post(url);
                break;
            case "PUT":
                response = request.when().put(url);
                break;
            case "DELETE":
                response = request.when().delete(url);
                break;
            case "PATCH":
                response = request.when().patch(url);
                break;
            default:
                throw new IllegalArgumentException("Unsupported HTTP method: " + method);
        }

        // Log response
        response.then().log().all();

        // Clear params after use
        requestParams.clear();
    }

    @And("I validate the response status code is {string}")
    public void iValidateTheResponseStatusCodeIs(String expectedStatusCodeKey) {
        // Get the actual status code from test data map
        String statusCodeStr = CommonSteps.getTestData(expectedStatusCodeKey);
        if (statusCodeStr == null) {
            // If not found in test data, use the value as-is (for backwards compatibility)
            statusCodeStr = expectedStatusCodeKey;
        }

        int expectedStatusCode = Integer.parseInt(statusCodeStr);
        int actualStatusCode = response.getStatusCode();
        assertEquals("Status code should match", expectedStatusCode, actualStatusCode);
    }

    @And("I validate the response body has {string} as {string}")
    public void iValidateTheResponseBodyHasAs(String jsonPath, String expectedValueKey) {
        // Get the actual expected value from test data map
        String expectedValue = CommonSteps.getTestData(expectedValueKey);
        if (expectedValue == null) {
            // If not found in test data, use the value as-is (for backwards compatibility)
            expectedValue = expectedValueKey;
        }

        response.then().body(jsonPath, equalTo(expectedValue));

        // Alternative way to validate
        String actualValue = response.jsonPath().getString(jsonPath);
        assertEquals("Response body value should match for path: " + jsonPath,
                expectedValue, actualValue);
    }
}
