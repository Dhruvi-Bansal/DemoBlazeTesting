Feature: Shopping cart management

  Background:
    Given the DemoBlaze home page is opened

  Scenario: Verify product details in cart
    When the user selects the "Phones" category
    And the user selects the "Samsung galaxy s6" product
    And the user clicks Add to Cart
    And the user opens the shopping cart
    Then the product "Samsung galaxy s6" should be displayed in the cart
    And the product price should be displayed correctly

  Scenario: Verify cart total
    When the user selects the "Phones" category
    And the user selects the "Samsung galaxy s6" product
    And the user clicks Add to Cart
    And the user opens the shopping cart
    Then the cart total should match the product price

  Scenario: Delete a product from cart
    When the user selects the "Phones" category
    And the user selects the "Samsung galaxy s6" product
    And the user clicks Add to Cart
    And the user opens the shopping cart
    And the user deletes the product "Samsung galaxy s6"
    Then the product "Samsung galaxy s6" should not be displayed in the cart

  Scenario: Delete all products from cart
    When the user selects the "Phones" category
    And the user selects the "Samsung galaxy s6" product
    And the user clicks Add to Cart
    And the user opens the shopping cart
    And the user deletes the product "Samsung galaxy s6"
    Then the cart should be empty