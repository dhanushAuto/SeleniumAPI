package pages;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import utils.ConfigManager;
import java.util.List;

@SuppressWarnings("unused")
public class api_pages {

	private Response response;
	private String baseUri = "https://reqres.in";

	public void setBaseUri(String baseUri) {
		this.baseUri = baseUri;
	}

	public void sendGetRequest(String endpoint) {
		response = RestAssured.given()
				.baseUri(baseUri)
				.auth().none()
				.when()
				.get(endpoint)
				.then()
				.extract()
				.response();
		System.out.println("Status Code : " + response.getStatusCode());
		System.out.println("Response Body:");
		String pretty = response.prettyPrint();
		// Also record response in ReportManager for text report and for listeners to pick up
		try {
			report.ReportManager.getInstance().addStepResult("Response", pretty);
		} catch (Exception e) {
			// ignore if report manager not available in this context
		}

	}

	public void sendGetRequest(String baseUri, String endpoint) {
		response = RestAssured.given()
				.baseUri(baseUri)
				.auth().none()
				.when()
				.get(endpoint)
				.then()
				.extract()
				.response();
	}

	public void sendPostRequest(String baseUri, String endpoint, Object body) {
		response = RestAssured.given()
				.baseUri(baseUri)
				.header("Content-Type", "application/json")
				.body(body)
				.when()
				.post(endpoint)
				.then()
				.extract()
				.response();
	}

	public void sendPostRequest(String endpoint, String payloadFile) {
		String payload = readJsonPayload(payloadFile);
		response = RestAssured.given()
				.baseUri(baseUri)
				.header("Content-Type", "application/json")
				.body(payload)
				.when()
				.post(endpoint)
				.then()
				.extract()
				.response();
	}

	public void sendPutRequest(String baseUri, String endpoint, Object body) {
		response = RestAssured.given()
				.baseUri(baseUri)
				.header("Content-Type", "application/json")
				.body(body)
				.when()
				.put(endpoint)
				.then()
				.extract()
				.response();
	}

	public void sendPutRequest(String endpoint, String payloadFile) {
		String payload = readJsonPayload(payloadFile);
		response = RestAssured.given()
				.baseUri(baseUri)
				.header("Content-Type", "application/json")
				.body(payload)
				.when()
				.put(endpoint)
				.then()
				.extract()
				.response();
	}

	public void sendDeleteRequest(String baseUri, String endpoint) {
		response = RestAssured.given()
				.baseUri(baseUri)
				.when()
				.delete(endpoint)
				.then()
				.extract()
				.response();
	}

	public void sendDeleteRequest(String endpoint) {
		response = RestAssured.given()
				.baseUri(baseUri)
				.when()
				.delete(endpoint)
				.then()
				.extract()
				.response();
	}

	public void verifyResponseStatus(String expectedStatusCodeKey) {
		int expectedCode = resolveStatusCode(expectedStatusCodeKey);
		Assert.assertEquals(response.statusCode(), expectedCode,
				"Expected status code " + expectedCode + " but got " + response.statusCode());
	}

	public void verifyResponseField(String fieldName) {
		Assert.assertNotNull(response.jsonPath().get(fieldName),
				"Response does not contain field: " + fieldName);
	}

	public void verifyFieldIsInteger(String fieldName) {
		Object fieldValue = response.jsonPath().get(fieldName);
		Assert.assertNotNull(fieldValue, "Field '" + fieldName + "' is null");
		Assert.assertTrue(fieldValue instanceof Integer || fieldValue instanceof Long,
				"Field '" + fieldName + "' is not an integer. Got: " + fieldValue.getClass().getSimpleName());
	}

	public void verifyFieldIsArray(String fieldName) {
		Object fieldValue = response.jsonPath().get(fieldName);
		Assert.assertNotNull(fieldValue, "Field '" + fieldName + "' is null");
		Assert.assertTrue(fieldValue instanceof List,
				"Field '" + fieldName + "' is not an array. Got: " + fieldValue.getClass().getSimpleName());
	}

	public void verifyFieldIsValidList(String fieldName) {
		Object fieldValue = response.jsonPath().get(fieldName);
		Assert.assertNotNull(fieldValue, "Field '" + fieldName + "' is null");
		Assert.assertTrue(fieldValue instanceof List,
				"Field '" + fieldName + "' is not a list");
	}

	public void verifyResponseFieldValue(String fieldName, String expectedValue) {
		String resolvedValue = resolveConfigValue(expectedValue);
		Object actualValue = response.jsonPath().get(fieldName);
		Assert.assertEquals(actualValue, resolvedValue,
				"Field " + fieldName + " has value " + actualValue + " but expected " + resolvedValue);
	}

	public Response getResponse() {
		return response;
	}

	/**
	 * Helper method to resolve status code from config key
	 */
	private int resolveStatusCode(String statusCodeKey) {
		if (isConfigKey(statusCodeKey)) {
			String configValue = ConfigManager.getInstance().getProperty(statusCodeKey);
			return Integer.parseInt(configValue);
		}
		try {
			return Integer.parseInt(statusCodeKey);
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("Invalid status code: " + statusCodeKey);
		}
	}

	/**
	 * Helper method to resolve a single config value
	 */
	private String resolveConfigValue(String value) {
		if (isConfigKey(value)) {
			return ConfigManager.getInstance().getProperty(value);
		}
		return value;
	}

	/**
	 * Helper method to check if a string is a config key (contains dots)
	 */
	private boolean isConfigKey(String value) {
		return value != null && value.contains(".") && !value.contains("/");
	}

	/**
	 * Read JSON payload from file
	 */
	private String readJsonPayload(String payloadFile) {
		try {
			java.nio.file.Path path = java.nio.file.Paths.get("src/test/resources/payloads/" + payloadFile);
			return new String(java.nio.file.Files.readAllBytes(path));
		} catch (Exception e) {
			throw new RuntimeException("Error reading payload file: " + payloadFile, e);
		}
	}

}
