@logout
Feature: User Logout
  As a logged-in user
  I want to log out of the application
  So that my session is ended securely

  @smoke
  Scenario: User logs out successfully
    Given the user is logged in with valid credentials
    And the user is on the inventory page
    When the user clicks logout from the menu
    Then the user should be redirected to the login page
