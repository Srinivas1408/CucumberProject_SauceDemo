Feature: Menu Navigation and Application Navigation

  Background:
    Given User should navigate to the application
    And User should be login as "standard_user" and "secret_sauce"
    When User should clicks login button
    Then User should navigate to the products page

  Scenario: Verify menu button is displayed

    When User clicks the menu button
    Then User verify menu panel is displayed

  Scenario: Verify All Items navigation

    When User clicks the menu button
    And User clicks All Items
    Then User should navigate to the products page

  Scenario: Verify About page navigation

    When User clicks the menu button
    And User clicks About
    Then User verify Sauce Labs page is opened

  Scenario: Verify Reset App State

    When User adds Backpack to cart
    Then Cart badge should display "1"
    When User clicks the menu button
    And User clicks Reset App State
    Then Cart badge should disappear

  Scenario: Verify Logout

    When User clicks the menu button
    And User clicks the logout button
    Then User should navigate to the login page

  Scenario: Verify Browser Back navigation

    When User clicks Backpack
    Then User verify Backpack product details
    When User clicks browser back button
    Then User should navigate to the products page

  Scenario: Verify Browser Refresh

    When User refreshes the browser
    Then User should navigate to the products page

  Scenario: Verify Browser Forward navigation

    When User clicks Backpack
    Then User verify Backpack product details
    When User clicks browser back button
    Then User should navigate to the products page
    When User clicks browser forward button
    Then User verify Backpack product details