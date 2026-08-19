Feature: DemoBlaze User Registration

  Background:
    Given the DemoBlaze home page is opened

  Scenario: Register with valid credentials
    When the user opens the Sign Up modal
    And the user enters a unique username
    And the user enters the password "Test@123"
    And the user clicks the Sign Up button
    Then the registration should be successful

  Scenario: Register with existing username
    When the user opens the Sign Up modal
    And the user enters the username "demoblaze"
    And the user enters the password "demoblaze"
    And the user clicks the Sign Up button
    Then the registration should fail

  Scenario: Register with blank username
    When the user opens the Sign Up modal
    And the user enters the password "Test@123"
    And the user clicks the Sign Up button
    Then the registration should fail

  Scenario: Register with blank password
    When the user opens the Sign Up modal
    And the user enters the username "testuser12345"
    And the user clicks the Sign Up button
    Then the registration should fail