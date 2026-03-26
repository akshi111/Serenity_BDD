Feature: Login to CRM application

  Scenario: Login with valid credentials and validate logged in successfully
    Given User launches the application
    When User enters valid credentials
    And User clicks on login button
    Then User should be logged in successfully