@mobile @login
Feature: Login

  As a registered mobile user
  I want to log in with my credentials
  So that I can access the app's secure area

  Background:
    Given I am on the mobile login screen

  @smoke
  Scenario: Successful login with valid credentials
    When I enter mobile username "tomsmith" and password "SuperSecretPassword!"
    Then I should see the mobile success message "Welcome"

  @smoke
  Scenario: Failed login with invalid credentials
    When I enter mobile username "wronguser" and password "wrongpass"
    Then I should see the mobile error message "Invalid credentials"
