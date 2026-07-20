Feature: Product Sorting and Filter Validation

  Background:
    Given User should navigate to the application
    And User should be login as "standard_user" and "secret_sauce"
    When User should clicks login button
    Then User should navigate to the products page

  Scenario: Verify product sorting by Name (A to Z)

    When User selects "Name (A to Z)" from the sort dropdown
    Then User verify products are sorted from A to Z

  Scenario: Verify product sorting by Name (Z to A)

    When User selects "Name (Z to A)" from the sort dropdown
    Then User verify products are sorted from Z to A

  Scenario: Verify product sorting by Price (Low to High)

    When User selects "Price (low to high)" from the sort dropdown
    Then User verify products are sorted from Low to High price

  Scenario: Verify product sorting by Price (High to Low)

    When User selects "Price (high to low)" from the sort dropdown
    Then User verify products are sorted from High to Low price

  Scenario: Verify selected sort option is displayed

    When User selects "Name (Z to A)" from the sort dropdown
    Then User verify selected sort option is "Name (Z to A)"

  Scenario: Verify changing sort options multiple times

    When User selects "Price (low to high)" from the sort dropdown
    Then User verify products are sorted from Low to High price
    When User selects "Price (high to low)" from the sort dropdown
    Then User verify products are sorted from High to Low price
    When User selects "Name (A to Z)" from the sort dropdown
    Then User verify products are sorted from A to Z

  Scenario: Verify sort dropdown contains all available options

    Then User verify sort dropdown contains all sorting options