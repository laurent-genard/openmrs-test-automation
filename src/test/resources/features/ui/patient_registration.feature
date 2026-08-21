Feature: Patient registration
  As an OpenMRS user
  I want to register a patient
  So that the patient can be managed in OpenMRS

  Background:
    Given I am on the patient registration page

  @smoke @requiresUiLogin
  Scenario: Register a patient with valid information
    When I register a patient with valid information
    Then the message "Patient saved" should be displayed
    And the registered patient's dashboard should be displayed

  @requiresUiLogin @negative
  Scenario Outline: Register a patient with missing mandatory information
    When I attempt to create a person without <missing information>
    Then the <missing information> error message should display "<message>"
    Examples:
      | missing information | message                                |
      | name                | Please select a name                   |
      | birthdate or age    | Please select a valid birthdate or age |
      | gender              | Please select a gender                 |
