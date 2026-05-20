

Feature: feature to test login functionality

  @smoketests
  Scenario: Check the login functionality with valid credentials
  
    Given user is on login page
    When user enters username
    And clicks on login button
    Then user is navigate to the home page

 
