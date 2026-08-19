Feature: Product Categories and Product Details

  @TC04
  Scenario: Verify product category and product details

    Given User is on the DemoBlaze home page
    When User clicks on the "Laptops" category
    Then Laptop products should be displayed
    When User clicks on the "MacBook air" product
    Then Product details page should be displayed
    And Product name should be "MacBook air"
    And Product price should be displayed
    And Product image should be displayed
    And Product description should be displayed