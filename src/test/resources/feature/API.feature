Feature: User Records API Tests - ReqRes
  As a tester
  I want to test CRUD operations on the users API
  So that I can verify the API functionality

  Background:
    Given the API base URI is "base.uri"

  @Smoke
  Scenario: Get a single user record successfully
    When I send a GET request to "/users/1"
    Then the response status code should be "status.ok"
    And the response should contain "id" field
    And the response should contain "name" field
    And the response should contain "email" field


  Scenario: Verify response structure for user records
    When I send a GET request to "/users/1"
    Then the response status code should be "status.ok"
    And the response field "total" should be an integer
    And the response field "page" should be an integer
    And the response field "per_page" should be an integer
    And the response field "data" should be an array

  Scenario: Get user records with pagination
    When I send a GET request to "/users"
    Then the response status code should be "status.ok"
    And the response should contain "data" field
    And the response field "page" value should be "1"
    And the response field "per_page" value should be "10"

  Scenario: Handle empty user records
    When I send a GET request to "/users"
    Then the response status code should be "status.ok"
    And the response field "data" should be a valid list

