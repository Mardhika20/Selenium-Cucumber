#Feature: Login SauceDemo
#
#  Background:
#    Given User is on login page
#
#  Scenario: Login with valid credential
#    When User input username "standard_user"
#    And User input password "secret_sauce"
#    And User click login button
#    Then User redirected to inventory page

Feature: Login SauceDemo

  Background:
    Given User is on login page

  @positive
  Scenario: Login with valid account

    When User input username "standard_user"
    And User input password "secret_sauce"
    And User click login button
    Then User redirected to inventory page

  @negative
  Scenario: Login with invalid password

    When User input username "standard_user"
    And User input password "wrong_password"
    And User click login button
    Then User failed login