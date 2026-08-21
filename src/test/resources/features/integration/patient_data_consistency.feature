@integration @requiresUiLogin
Feature: Patient data consistency
  As an OpenMRS user
  I want patient information maintained through the API
  To be reflected in the application

  Background:
    Given a patient has been registered through the API
    And I am on the patient search page

  @smoke
  Scenario: Find a patient registered through the API
    When I search for the patient in the application
    Then the patient should be displayed in the search results

  Scenario: Display a patient identifier updated through the API
    When I update the patient's identifier through the API
    And I search for the patient in the application
    Then the updated identifier should be displayed in the search results
