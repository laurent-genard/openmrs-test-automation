Feature: Patient creation
  As an OpenMRS API consumer
  I want invalid patient creation requests to be rejected
  So that patients cannot be created with invalid information

  @negative
  Scenario Outline: Create a patient without <field>
    When I send a patient creation request with the following fields overridden:
      | json pointer   | missing |
      | <json pointer> | true    |
    Then the response status should be 400
    Examples:
      | field       | json pointer |
      | a person    | /person      |
      | identifiers | /identifiers |

  @negative
  Scenario Outline: Create a patient with identifiers having invalid type
    When I send a patient creation request with the following fields overridden:
      | json pointer | value   | value type   |
      | /identifiers | <value> | <value type> |
    Then the response status should be 400
    Examples:
      | value | value type |
      | 1234  | integer    |
      | abcd  | string     |
      | true  | boolean    |
