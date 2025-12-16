Feature: Cart Functionality
  @order3
  Scenario: Add and remove item from cart
    Given I am logged in with standard user
    When I add the backpack to the cart
    Then The cart should contain 1 item
    When I remove the backpack from the cart
    Then The cart should be empty
