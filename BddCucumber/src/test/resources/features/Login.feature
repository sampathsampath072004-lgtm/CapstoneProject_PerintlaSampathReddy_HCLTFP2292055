Feature: OrangeHRM Login Functionality

  Scenario: Login with valid credentials
    Given user is on OrangeHRM login page
    When user enters valid username
    And user enters valid password
    And user clicks the login button
    Then user should navigate to dashboard

  Scenario: Login with invalid credentials
    Given user is on OrangeHRM login page
    When user enters invalid username
    And user enters invalid password
    And user clicks the login button
    Then user should see invalid credentials error

  Scenario: Verify login page title
    Given user is on OrangeHRM login page
    Then page title should be "OrangeHRM"