Feature: End-to-End Purchase Validation

  Background:
    Given User should navigate to the application
    And User should be login as "standard_user" and "secret_sauce"
    When User should clicks login button
    Then User should navigate to the products page

  Scenario: Verify complete purchase flow with one product

    When User adds Backpack to cart
    And User clicks cart icon
    Then User verify Backpack product name
    And User verify Backpack product price
    When User clicks Checkout button
    Then User verify Checkout Information page is displayed
    And User enters first name as "Srinivas"
    And User enters last name as "K"
    And User enters postal code as "613007"
    When User clicks continue button
    Then User verify Checkout Overview page is displayed
    And User verify payment information
    And User verify shipping information
    And User verify total price
    When User clicks finish button
    Then User verify order completed successfully
    When User clicks back home button
    Then User should navigate to the products page

  Scenario: Verify complete purchase flow with multiple products

    When User adds Backpack to cart
    And User adds Bike Light to cart
    And User adds Jacket to cart
    And User clicks cart icon
    Then User verify three products are displayed in cart
    When User clicks Checkout button
    And User enters first name as "Srinivas"
    And User enters last name as "K"
    And User enters postal code as "613007"
    And User clicks continue button
    And User clicks finish button
    Then User verify order completed successfully

  Scenario: Verify user can continue shopping before checkout

    When User adds Backpack to cart
    And User clicks cart icon
    And User clicks Continue Shopping button
    Then User should navigate to the products page

  Scenario: Verify remove product before checkout

    When User adds Backpack to cart
    And User clicks cart icon
    And User removes Backpack from cart
    Then User verify Backpack removed successfully

  Scenario: Verify checkout can be cancelled

    When User adds Backpack to cart
    And User clicks cart icon
    And User clicks Checkout button
    Then User verify Checkout Information page is displayed
    When User clicks cancel button
    Then User verify cart page is displayed