@checkout
Feature: Checkout Flow
  As a logged-in user with items in my cart
  I want to complete the checkout process
  So that I can place an order

  Background:
    Given the user is logged in with valid credentials
    And the user adds "Sauce Labs Backpack" to the cart
    And the user goes to the cart

  @smoke
  Scenario: Successful checkout with valid customer information
    When the user clicks checkout
    And the user fills in first name "John", last name "Doe", postal code "H3A 0G4"
    And the user clicks continue
    Then the user should be on the checkout overview page
    When the user clicks finish
    Then the order should be confirmed with "Thank you for your order!"

  @negative
  Scenario: Checkout fails when customer information is missing
    When the user clicks checkout
    And the user clicks continue without filling in the form
    Then a form error message should be displayed
    And the form error should contain "First Name is required"
