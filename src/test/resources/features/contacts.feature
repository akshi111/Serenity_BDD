Feature: Contact Management

  Background:
    Given User launches the application
    When User enters valid credentials
    And User clicks on login button
    Then User should be logged in successfully

  @CreateContact @Smoke
  Scenario: Create a new contact
    When User creates a new contact
    Then Contact should be displayed in Contacts page

  @DeleteContact @Regression
  Scenario: Delete a contact
    When User deletes the contact
    Then Contact should not be displayed

  @EditContact @Regression
  Scenario: Edit a contact
    When User updates a contact
    Then Updated contact should be displayed

  @ContactsMoreThan80
  Scenario: Create contact with long name
    When User enters FirstName and LastName with more than 81 characters
    Then validate the message should be displayed