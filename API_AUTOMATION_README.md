# API Automation Documentation

## Overview
This document provides comprehensive guidance on automating the ReqRes API endpoints, specifically the User Records API.

## API Endpoint
- **Base URL**: `https://reqres.in`
- **Endpoint**: `/api/test-suite/collections/users/records`
- **Full URL**: `https://reqres.in/api/test-suite/collections/users/records`

## Response Structure
The API returns a JSON response with the following structure:
```json
{
  "data": [],
  "total": 0,
  "page": 1,
  "per_page": 20
}
```

### Response Fields
- **data** (array): Array of user records
- **total** (integer): Total number of users in the system
- **page** (integer): Current page number (default: 1)
- **per_page** (integer): Number of records per page (default: 20)

## Available Test Classes

### 1. UserRecordsApiTest (Standalone TestNG Tests)
Location: `src/test/java/tests/api/UserRecordsApiTest.java`

This class contains 10 comprehensive test cases for the User Records API:

#### Test Cases:
1. **testGetAllUserRecords** - Verifies successful GET request (Status: 200)
2. **testResponseStructure** - Validates all required fields are present
3. **testResponseFieldTypes** - Verifies correct data types for each field
4. **testGetUserRecordsWithPagination** - Tests pagination parameters
5. **testEmptyDataArray** - Validates data array handling
6. **testResponseHeaders** - Checks Content-Type header
7. **testResponseTime** - Ensures response time < 5 seconds
8. **testTotalCountValue** - Validates total count is non-negative
9. **testPageValueIsPositive** - Verifies page value is positive
10. **testPerPageValueIsPositive** - Verifies per_page value is positive

#### Running Tests
```bash
# Run all API tests
mvn test -Dtest=UserRecordsApiTest

# Run specific test
mvn test -Dtest=UserRecordsApiTest#testGetAllUserRecords
```

### 2. Cucumber BDD Tests
Location: `src/test/resources/feature/API.feature`

BDD test scenarios for API automation using Cucumber:

#### Feature Scenarios:
- **Get all user records successfully** - Basic GET request validation
- **Verify response structure for user records** - Field type validation
- **Get user records with pagination** - Pagination parameter testing
- **Handle empty user records** - Data array handling

#### Running BDD Tests
```bash
# Run all BDD tests
mvn test -Dtest=RunCucumberTest

# Run specific feature
mvn test -Dtest=RunCucumberTest -Dcucumber.options="src/test/resources/feature/API.feature"
```

## Step Definitions

### Available Steps
Located in: `src/test/java/steps/api_steps.java`

```gherkin
# Setup
Given the API base URI is "<uri>"

# HTTP Methods
When I send a GET request to "<endpoint>"
When I send a POST request to "<endpoint>" with payload from "<file>"
When I send a PUT request to "<endpoint>" with payload from "<file>"
When I send a DELETE request to "<endpoint>"

# Response Verification
Then the response status code should be "<code>"
And the response should contain "<field>" field
And the response field "<field>" should be an integer
And the response field "<field>" should be an array
And the response field "<field>" should be a valid list
And the response field "<field>" value should be "<value>"
```

## Page Object Model

### API Pages Class
Location: `src/test/java/pages/api_pages.java`

#### Key Methods:
- `setBaseUri(String baseUri)` - Set API base URI
- `sendGetRequest(String endpoint)` - Send GET request
- `sendPostRequest(String endpoint, String payloadFile)` - Send POST with payload
- `sendPutRequest(String endpoint, String payloadFile)` - Send PUT with payload
- `sendDeleteRequest(String endpoint)` - Send DELETE request
- `verifyResponseStatus(String expectedStatusCode)` - Verify HTTP status
- `verifyResponseField(String fieldName)` - Check field existence
- `verifyFieldIsInteger(String fieldName)` - Validate integer field
- `verifyFieldIsArray(String fieldName)` - Validate array field
- `verifyFieldIsValidList(String fieldName)` - Validate list
- `verifyResponseFieldValue(String fieldName, String expectedValue)` - Verify field value

## Configuration

### Config File
Location: `src/test/resources/config.properties`

Key configuration properties:
```properties
base.uri=https://reqres.in
resource.users.records=/api/test-suite/collections/users/records
endpoint.get.users=/api/test-suite/collections/users/records

status.ok=200
status.created=201
status.bad.request=400
status.unauthorized=401
status.not.found=404

header.content.type=application/json
pagination.page=1
pagination.per.page=10
timeout.default=10
```

## Test Data

### Payload Files
Located: `src/test/resources/payloads/`

1. **createUser.json** - Standard user creation payload
2. **createUserAdmin.json** - Admin user creation payload

### Test Data
Located: `src/test/resources/testdata/`

- **api_test_data.json** - Sample test data and API documentation

## Logging

All API tests use LoggerUtils for comprehensive logging:
- Tests log request/response details
- API response times are tracked
- Field validations are logged
- Errors are properly reported

## Best Practices

### 1. Test Isolation
- Each test is independent and can run in any order
- Tests clean up their state after execution
- No test depends on another test's data

### 2. Data-Driven Testing
- Use config.properties for environment-specific data
- Payload files for API request bodies
- Test data JSON for complex scenarios

### 3. Assertion Messages
- All assertions include descriptive messages
- Messages specify expected vs actual values
- Failures are easy to debug

### 4. Response Validation
- Always validate HTTP status codes
- Check response structure before parsing fields
- Verify data types match expectations

### 5. Error Handling
- API exceptions are caught and logged
- File reading errors are reported clearly
- Invalid responses generate helpful error messages

## Troubleshooting

### Common Issues

1. **Connection Timeout**
   - Verify internet connectivity
   - Check base URI in config.properties
   - Ensure API endpoint is accessible

2. **Invalid JSON Response**
   - Verify API endpoint returns valid JSON
   - Check API server is running
   - Review API response in browser first

3. **Payload Not Found**
   - Ensure payload files exist in `src/test/resources/payloads/`
   - Verify file name matches step definition
   - Check JSON syntax in payload files

4. **Test Failures**
   - Check logs for detailed error messages
   - Verify expected values in assertions
   - Review API response structure

## Advanced Usage

### Custom Assertions
Create custom assertions in `api_pages.java` for specific validations:

```java
public void verifyCustomField(String fieldName, CustomValidator validator) {
    Object value = response.jsonPath().get(fieldName);
    Assert.assertTrue(validator.validate(value), "Custom validation failed");
}
```

### Response Caching
Store response for multiple assertions:

```java
public Response getResponse() {
    return response;
}
```

### Parallel Execution
Configure TestNG for parallel test execution:

```xml
<suite parallel="methods" thread-count="5">
</suite>
```

## Integration with CI/CD

Run tests in CI/CD pipeline:
```bash
# Maven
mvn clean test

# With specific test suite
mvn clean test -Dgroups=api

# Generate reports
mvn clean test surefire-report:report
```

## Support

For issues or questions:
1. Check test logs in `logs/` directory
2. Review test data in `src/test/resources/`
3. Verify configuration in `config.properties`
4. Check API endpoint documentation at `https://reqres.in/`

