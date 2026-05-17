@login
Feature: User Login
  As a registered user
  I want to log in to the SauceDemo application
  So that I can browse products and place orders

  Background:
    Given the user is on the login page

  @smoke
  Scenario: Successful login with valid credentials
    When the user enters valid username and password
    And the user clicks the login button
    Then the user should be redirected to the inventory page

  @negative
  Scenario: Failed login with invalid credentials
    When the user enters "wrong_user" as username and "wrong_pass" as password
    And the user clicks the login button
    Then an error message should be displayed
    And the error should contain "Username and password do not match"

  @negative
  Scenario: Failed login with empty credentials
    When the user clicks the login button
    Then an error message should be displayed
    And the error should contain "Username is required"

  @negative
  Scenario: Locked out user cannot log in
    When the user enters the locked out username and password
    And the user clicks the login button
    Then an error message should be displayed
    And the error should contain "Sorry, this user has been locked out"
