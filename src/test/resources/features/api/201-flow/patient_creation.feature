Feature: Patient creation
  As an OpenMRS API consumer
  I want to create patients
  So that new patients can be registered in the system

  @smoke
  Scenario: Create a patient with valid information
    When I send a patient creation request
    Then the response status should be 201
