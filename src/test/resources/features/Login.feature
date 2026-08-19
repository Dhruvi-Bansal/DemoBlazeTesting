Feature: DemoBlaze User Login and Logout

  Background:
    Given the DemoBlaze home page is opened

  Scenario: Login with valid credentials
    When the user opens the Login modal
    And the user enters login username "demoblaze"
    And the user enters login password "demoblaze"
    And the user clicks the Login button
    Then the user should be logged in

  Scenario: Login with invalid credentials
    When the user opens the Login modal
    And the user enters login username "invalidUser123"
    And the user enters login password "wrongPassword"
    And the user clicks the Login button
    Then the login should fail

  Scenario: Login with blank username
    When the user opens the Login modal
    And the user enters login password "demoblaze"
    And the user clicks the Login button
    Then the login should fail

  Scenario: Login with blank password
    When the user opens the Login modal
    And the user enters login username "demoblaze"
    And the user clicks the Login button
    Then the login should fail

  Scenario: Logout successfully
    When the user opens the Login modal
    And the user enters login username "demoblaze"
    And the user enters login password "demoblaze"
    And the user clicks the Login button
    And the user clicks the Logout button
    Then the user should be logged out