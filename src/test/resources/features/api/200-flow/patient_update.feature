Feature: Patient update
  As an OpenMRS API consumer
  I want to update patients
  So that existing patient information can be kept up to date

  @smoke
  Scenario: Update an existing patient's identifier
    Given a patient has been registered
    When I update the patient's identifier
    Then the response status should be 200
    When I retrieve the patient
    Then the response status should be 200
    And the retrieved patient should have the updated identifier
