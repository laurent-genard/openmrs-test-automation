Feature: Patient retrieval
  As an OpenMRS API consumer
  I want to retrieve patients
  So that I can access their registered information

  @smoke
  Scenario: Retrieve an existing patient
    Given a patient has been registered
    When I retrieve the patient
    Then the response status should be 200
    And the retrieved patient should contain the patient information
