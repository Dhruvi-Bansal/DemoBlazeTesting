Feature: DemoBlaze Home Page and Navigation

  Background:
    Given the DemoBlaze home page is opened

  Scenario: Verify home page elements
    Then the Home link should be displayed
    And the Cart link should be displayed
    And the Login link should be displayed
    And the Sign Up link should be displayed

  Scenario: Navigate to Cart page
    When the user clicks the Cart link
    Then the Cart page should be displayed

  Scenario: Navigate back to Home page
    When the user clicks the Cart link
    And the user clicks the Home link
    Then the Home page should be displayed

  Scenario: Verify product categories
    Then the Phones category should be displayed
    And the Laptops category should be displayed
    And the Monitors category should be displayed