Feature: User authentication
  As an OpenMRS user
  I want to authenticate to the application
  So that I can access the functionality available to me

  Background:
    Given I am on the OpenMRS login page

  @smoke
  Scenario: Login with valid credentials
    When I authenticate with valid credentials
    Then the home page should display the welcome message "Hello, Super. Welcome to OpenMRS."

  @negative
  Scenario: Login with invalid credentials
    When I authenticate with invalid credentials
    Then the error message "Invalid username/password. Please try again." should be displayed
