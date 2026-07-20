Feature: Checkout Process

  Background:
    Given User should navigate to the application
    And User should be login as "standard_user" and "secret_sauce"
    When User should clicks login button
    Then User should navigate to the products page
    When User adds Backpack to cart
    And User clicks cart icon
    And User clicks Checkout button

  Scenario: Verify Checkout Information page is displayed

    Then User verify Checkout Information page is displayed

  Scenario: Verify checkout with valid information

    And User enters first name as "Srinivas"
    And User enters last name as "JG"
    And User enters postal code as "613007"
    When User clicks continue button
    Then User verify Checkout Overview page is displayed

  Scenario: Verify checkout with empty first name

    And User enters first name as ""
    And User enters last name as "JG"
    And User enters postal code as "613007"
    When User clicks continue button
    Then User verify first name required error message

  Scenario: Verify checkout with empty last name

    And User enters first name as "Srinivas"
    And User enters last name as ""
    And User enters postal code as "613007"
    When User clicks continue button
    Then User verify last name required error message

  Scenario: Verify checkout with empty postal code

    And User enters first name as "Srinivas"
    And User enters last name as "K"
    And User enters postal code as ""
    When User clicks continue button
    Then User verify postal code required error message

  Scenario: Verify checkout with all fields empty

    And User enters first name as ""
    And User enters last name as ""
    And User enters postal code as ""
    When User clicks continue button
    Then User verify first name required error message

  Scenario: Verify Cancel button

    When User clicks cancel button
    Then User verify cart page is displayed

  Scenario: Verify Checkout Overview page

    And User enters first name as "Srinivas"
    And User enters last name as "K"
    And User enters postal code as "613007"
    When User clicks continue button
    Then User verify Checkout Overview page is displayed
    And User verify payment information
    And User verify shipping information
    And User verify total price

  Scenario: Verify Finish button

    And User enters first name as "Srinivas"
    And User enters last name as "K"
    And User enters postal code as "613007"
    When User clicks continue button
    And User clicks finish button
    Then User verify order completed successfully

  Scenario: Verify Back Home button

    And User enters first name as "Srinivas"
    And User enters last name as "K"
    And User enters postal code as "613007"
    When User clicks continue button
    And User clicks finish button
    And User clicks back home button
    Then User should navigate to the products page