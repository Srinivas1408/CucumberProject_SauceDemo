Feature: User Authentication

  Background:
    Given User should navigate to the application

  Scenario Outline: Verify successful login with valid credentials

    And User should be login as "<username>" and "<password>"
    When User should clicks login button
    Then User should navigate to the products page

    Examples:
      | username                   | password      |
      | standard_user              | secret_sauce |
      | problem_user               | secret_sauce |
      | performance_glitch_user    | secret_sauce |

  Scenario: Verify login with locked out user

    And User should be login as "locked_out_user" and "secret_sauce"
    When User should clicks login button
    Then User should see locked out user error message

  Scenario: Verify login with invalid username

    And User should be login as "invalid_user" and "secret_sauce"
    When User should clicks login button
    Then User should see invalid credentials error message

  Scenario: Verify login with invalid password

    And User should be login as "standard_user" and "invalid_password"
    When User should clicks login button
    Then User should see invalid credentials error message

  Scenario: Verify login with invalid username and invalid password

    And User should be login as "invalid_user" and "invalid_password"
    When User should clicks login button
    Then User should see invalid credentials error message

  Scenario: Verify login with empty username

    And User should be login as "" and "secret_sauce"
    When User should clicks login button
    Then User should see username required error message

  Scenario: Verify login with empty password

    And User should be login as "standard_user" and ""
    When User should clicks login button
    Then User should see password required error message

  Scenario: Verify login with empty username and password

    And User should be login as "" and ""
    When User should clicks login button
    Then User should see username required error message

  Scenario: Verify successful logout

    And User should be login as "standard_user" and "secret_sauce"
    When User should clicks login button
    And User clicks the menu button
    And User clicks the logout button
    Then User account should be logout successfully