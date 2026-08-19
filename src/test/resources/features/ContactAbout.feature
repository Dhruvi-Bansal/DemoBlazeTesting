Feature: Contact Us and About Us

  @TC08
  Scenario: Verify Contact Us functionality

    Given User is on the DemoBlaze home page
    When User opens the Contact Us modal
    Then Contact Us modal should be displayed
    When User enters contact email "test@gmail.com"
    And User enters contact name "Ayushi"
    And User enters message "This is a test message"
    And User sends the contact message
    Then Contact message should be sent successfully


  @TC08
  Scenario: Verify About Us functionality

    Given User is on the DemoBlaze home page
    When User opens the About Us modal
    Then About Us modal should be displayed
    And About Us information should be displayed
    When User closes the About Us modal
    Then About Us modal should be closed