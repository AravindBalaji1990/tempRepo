Feature: Login feature for swag lab application

  Background:
    Given User will be able to open the app in andorid

  Scenario: Test the valid user login
    When the user enter the username
    And the user enter the password
    Then the user clicks the login
    Then the user is able to view the dashbaord