Feature: Patient retrieval
  As an OpenMRS API consumer
  I want requests for non-existing patients to be rejected
  So that unavailable patient information is handled appropriately
  
  @negative
  Scenario: Retrieve a non-existing patient
    When I retrieve a patient with a non-existing UUID
    Then the response status should be 404
