Feature: Product Page

  Background:
    Given User should navigate to the application
    And User should be login as "standard_user" and "secret_sauce"
    When User should clicks login button
    Then User should navigate to the products page

  Scenario: Verify product page is displayed

    Then User verify the product page is displayed

  Scenario: Verify six products are displayed

    Then User verify six products are displayed

  Scenario: Verify all product names are displayed

    Then User verify all product names are displayed

  Scenario: Verify all product prices are displayed

    Then User verify all product prices are displayed

  Scenario: Verify add Backpack to cart

    When User adds Backpack to cart
    Then Cart badge should display "1"

  Scenario: Verify add multiple products to cart

    When User adds Backpack to cart
    And User adds Bike Light to cart
    And User adds Jacket to cart
    Then Cart badge should display "3"

  Scenario: Verify remove Backpack from cart

    When User adds Backpack to cart
    Then Cart badge should display "1"
    When User removes Backpack from cart
    Then Cart badge should disappear

  Scenario: Verify Backpack product details

    When User clicks Backpack
    Then User verify Backpack product details

  Scenario: Verify sorting by Name (A to Z)

    When User sorts products by "Name (A to Z)"
    Then User verify products are sorted in ascending order

  Scenario: Verify sorting by Name (Z to A)

    When User sorts products by "Name (Z to A)"
    Then User verify products are sorted in descending order

  Scenario: Verify sorting by Price (Low to High)

    When User sorts products by "Price (low to high)"
    Then User verify products are sorted by low to high price

  Scenario: Verify sorting by Price (High to Low)

    When User sorts products by "Price (high to low)"
    Then User verify products are sorted by high to low price