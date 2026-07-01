package steps;

import io.cucumber.java.en.*;
import pages.api_pages;
import utils.ConfigManager;

@SuppressWarnings("unused")
public class api_steps {

    api_pages apiPages = new api_pages();

    @Given("the API base URI is {string}")
    public void setApiBaseUri(String configKey) {
        String baseUri = resolveValue(configKey);
        apiPages.setBaseUri(baseUri);
    }

    @When("I send a GET request to {string}")
    public void sendGetRequest(String endpoint) {
        String resolvedEndpoint = resolveValue(endpoint);
        apiPages.sendGetRequest(resolvedEndpoint);
    }

    @When("I send a POST request to {string} with payload from {string}")
    public void sendPostRequest(String endpoint, String payloadFile) {
        String resolvedEndpoint = resolveValue(endpoint);
        apiPages.sendPostRequest(resolvedEndpoint, payloadFile);
    }

    @When("I send a PUT request to {string} with payload from {string}")
    public void sendPutRequest(String endpoint, String payloadFile) {
        String resolvedEndpoint = resolveValue(endpoint);
        apiPages.sendPutRequest(resolvedEndpoint, payloadFile);
    }

    @When("I send a DELETE request to {string}")
    public void sendDeleteRequest(String endpoint) {
        String resolvedEndpoint = resolveValue(endpoint);
        apiPages.sendDeleteRequest(resolvedEndpoint);
    }

    @Then("the response status code should be {string}")
    public void verifyResponseStatus(String expectedStatusCode) {
        apiPages.verifyResponseStatus(expectedStatusCode);
    }

    @And("the response should contain {string} field")
    public void verifyResponseField(String fieldName) {
        apiPages.verifyResponseField(fieldName);
    }

    @And("the response field {string} should be an integer")
    public void verifyFieldIsInteger(String fieldName) {
        apiPages.verifyFieldIsInteger(fieldName);
    }

    @And("the response field {string} should be an array")
    public void verifyFieldIsArray(String fieldName) {
        apiPages.verifyFieldIsArray(fieldName);
    }

    @And("the response field {string} should be a valid list")
    public void verifyFieldIsValidList(String fieldName) {
        apiPages.verifyFieldIsValidList(fieldName);
    }

    @And("the response field {string} value should be {string}")
    public void verifyResponseFieldValue(String fieldName, String expectedValue) {
        apiPages.verifyResponseFieldValue(fieldName, expectedValue);
    }

    /**
     * Helper method to resolve configuration values
     */
    private String resolveValue(String value) {
        if (value != null && value.contains(".") && !value.contains("/")) {
            String configValue = ConfigManager.getInstance().getProperty(value);
            return configValue != null ? configValue : value;
        }
        return value;
    }
}