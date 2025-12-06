Feature: Login Validation for HRMs portal

@validlog
  Scenario: Valid login
    Given user is able to access HRMS application
    When user enter valid username and password
    And user click on login button
    Then user is able to login successfully


  @username
  Scenario: invalid username
    Given user is able to access HRMS application
    When user enters empty username field
    And user enters valid password
    And user click on login button
    Then user should see an error message

    @password
    Scenario:invalid password
      Given user is able to access HRMS application
      When user enters valid username
      And user enters empty password field
      And user click on login button
      Then user should see an error message

      @credentials
      Scenario: invalid credentials
        Given user is able to access HRMS application
        When user enters invalid username and password
        And user click on login button
        Then user should see an error message

