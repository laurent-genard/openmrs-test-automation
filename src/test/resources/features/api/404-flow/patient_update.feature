Feature: Patient update
  As an OpenMRS API consumer
  I want invalid patient update requests to be rejected
  So that patient information cannot be updated for non-existing resources

  Background:
    Given a patient has been registered

  @negative
  Scenario: Update the identifier of a non-existing patient
    When I update its identifier for a non-existing patient
    Then the response status should be 404

  @negative
  Scenario: Update a non-existing identifier of an existing patient
    When I update a non-existing identifier for the patient
    Then the response status should be 404
