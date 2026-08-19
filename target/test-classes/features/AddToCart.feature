Feature: Add products to shopping cart

  Background:
    Given the DemoBlaze home page is opened

  Scenario: Add one product to cart
    When the user selects the "Phones" category
    And the user selects the "Samsung galaxy s6" product
    And the user clicks Add to Cart
    Then the product should be added successfully

  Scenario: Add two different products to cart
    When the user selects the "Phones" category
    And the user selects the "Samsung galaxy s6" product
    And the user clicks Add to Cart
    And the user navigates back to the home page
    And the user selects the "Laptops" category
    And the user selects the "Sony vaio i5" product
    And the user clicks Add to Cart
    Then both products should be added to the cart

  Scenario: Add products from different categories
    When the user selects the "Phones" category
    And the user selects the "Samsung galaxy s6" product
    And the user clicks Add to Cart
    And the user navigates back to the home page
    And the user selects the "Monitors" category
    And the user selects the "Apple monitor 24" product
    And the user clicks Add to Cart
    Then both selected products should be added to the cart

  Scenario: Verify added products in cart
    When the user selects the "Phones" category
    And the user selects the "Samsung galaxy s6" product
    And the user clicks Add to Cart
    And the user opens the shopping cart
    Then the product "Samsung galaxy s6" should be displayed in the cart
    And the product price should be displayed correctly