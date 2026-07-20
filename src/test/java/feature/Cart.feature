Feature: Shopping Cart

  Background:
    Given User should navigate to the application
    And User should be login as "standard_user" and "secret_sauce"
    When User should clicks login button
    Then User should navigate to the products page

  Scenario: Verify cart page is displayed

    When User adds Backpack to cart
    And User clicks cart icon
    Then User verify cart page is displayed

  Scenario: Verify Backpack product name in cart

    When User adds Backpack to cart
    And User clicks cart icon
    Then User verify Backpack product name

  Scenario: Verify Backpack product price in cart

    When User adds Backpack to cart
    And User clicks cart icon
    Then User verify Backpack product price

  Scenario: Verify Backpack quantity in cart

    When User adds Backpack to cart
    And User clicks cart icon
    Then User verify Backpack quantity

  Scenario: Verify remove Backpack from cart

    When User adds Backpack to cart
    And User clicks cart icon
    And User removes Backpack from cart
    Then User verify Backpack removed successfully

  Scenario: Verify Continue Shopping button

    When User adds Backpack to cart
    And User clicks cart icon
    And User clicks Continue Shopping button
    Then User should navigate to the products page

  Scenario: Verify multiple products in cart

    When User adds Backpack to cart
    And User adds Bike Light to cart
    And User adds Jacket to cart
    And User clicks cart icon
    Then User verify three products are displayed in cart

  Scenario: Verify Checkout button

    When User adds Backpack to cart
    And User clicks cart icon
    And User clicks Checkout button
    Then User verify Checkout Information page is displayed