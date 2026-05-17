@cart
Feature: Shopping Cart
  As a logged-in user
  I want to add and remove products from my cart
  So that I can manage my order before checkout

  Background:
    Given the user is logged in with valid credentials
    And the user is on the inventory page

  @smoke
  Scenario: Add a single product to the cart
    When the user adds "Sauce Labs Backpack" to the cart
    Then the cart badge should show 1 item
    And the cart should contain "Sauce Labs Backpack"

  Scenario: Add multiple products to the cart
    When the user adds "Sauce Labs Backpack" to the cart
    And the user adds "Sauce Labs Bike Light" to the cart
    Then the cart badge should show 2 items

  @smoke
  Scenario: Remove a product from the cart via the inventory page
    When the user adds "Sauce Labs Backpack" to the cart
    And the user removes "Sauce Labs Backpack" from the cart
    Then the cart badge should show 0 items

  Scenario: Remove a product from the cart page
    When the user adds "Sauce Labs Bolt T-Shirt" to the cart
    And the user goes to the cart
    Then the cart should contain "Sauce Labs Bolt T-Shirt"
    When the user removes "Sauce Labs Bolt T-Shirt" from the cart page
    Then the cart should be empty
