Feature: Test login functionality

  Scenario Outline: Check the login functionality with valiod crendential
    Given browser is open
    And user is on login page
    When user enters <usernames> and <passwords>
    And user clicks on login button
    Then user is navigated to the home page

    Examples: 
      | usernames | passwords |
      | Admin     | admin123  |
