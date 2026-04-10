@web @login
Feature: Login

  As a registered user
  I want to log in with my credentials
  So that I can access the secure area

  Background:
    Given I am on the login page

  @smoke
  Scenario: Successful login with valid credentials
    When I enter username "tomsmith" and password "SuperSecretPassword!"
    Then I should see the success message "You logged into a secure area!"

  @smoke
  Scenario: Failed login with invalid credentials
    When I enter username "wronguser" and password "wrongpass"
    Then I should see the error message "Your username is invalid!"

  @regression
  Scenario Outline: Login with multiple credential combinations
    When I enter username "<username>" and password "<password>"
    Then I should see the error message "<message>"

    Examples:
      | username   | password  | message                        |
      | wronguser  | wrongpass | Your username is invalid!      |
      | tomsmith   | wrongpass | Your password is invalid!      |
