Feature: Data Driven Login using Excel

  Background:
    Given User should navigate to the application

  Scenario: Verify data driven login with valid users from Excel
    When User reads login data from Excel file
    Then User verifies data driven login is successful
