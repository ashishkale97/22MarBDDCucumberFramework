Feature: login functionality

  Background:
    Given User is on Swag lab login

  Scenario: TC1-login with valid credentials
    When User enter username on swaglab login page "standard_user"
    And User enter password on swaglab login page "secret_sauce"
    And User click on login btn on swaglab login page
    Then Home page visible with logo text "Swag Labs"

  Scenario: TC2-login with invalid credentials
    When User enter username on swaglab login page "abc"
    And User enter password on swaglab login page "123"
    And User click on login btn on swaglab login page
    Then Error Massage "Epic sadface: Username and password do not match any user in this service" should visible