Feature: Place order and checkout

  Background:
    Given the DemoBlaze home page is opened

  Scenario: Place order with valid details
    When the user selects the "Phones" category
    And the user selects the "Samsung galaxy s6" product
    And the user clicks Add to Cart
    And the user opens the shopping cart
    And the user clicks Place Order
    And the user enters name "Dhruvi"
    And the user enters country "India"
    And the user enters city "Noida"
    And the user enters credit card "4111111111111111"
    And the user enters month "08"
    And the user enters year "2026"
    And the user clicks Purchase
    Then the purchase confirmation should be displayed

  Scenario: Place order with blank details
    When the user selects the "Phones" category
    And the user selects the "Samsung galaxy s6" product
    And the user clicks Add to Cart
    And the user opens the shopping cart
    And the user clicks Place Order
    And the user clicks Purchase
    Then an order validation alert should be displayed

  Scenario: Verify order amount
    When the user selects the "Phones" category
    And the user selects the "Samsung galaxy s6" product
    And the user clicks Add to Cart
    And the user opens the shopping cart
    And the user clicks Place Order
    Then the order modal should be displayed
    And the order form should contain the customer details fields