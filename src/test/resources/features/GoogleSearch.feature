Feature: Google Search Functionality

  Scenario: Launch Google and verify page title
    Given User navigates to Google homepage
    When User verifies Google page is loaded
    Then Application should display Google search page
