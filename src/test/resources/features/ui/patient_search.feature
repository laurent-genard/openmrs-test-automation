Feature: Patient search
  As an OpenMRS user
  I want to search for patients
  So that I can access their patient records

  Background:
    Given I am on the patient search page

  @requiresUiLogin @smoke
  Scenario: Search for an existing patient
    Given a patient has been registered
    When I search for the patient
    Then the patient should be displayed in the search results

  @requiresUiLogin @negative
  Scenario: Search for a non-existing patient
    When I search for a non-existing patient
    Then the search results should display the message "No matching records found"
