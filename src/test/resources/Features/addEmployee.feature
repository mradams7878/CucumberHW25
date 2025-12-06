Feature: Adding employees to HRMS

  Background:
    When user enter valid username and password
    And user click on login button
    Then user is able to login successfully

@addNoId
    Scenario: Add employee without ID
    When user click on PIM option
    And user click on Add Employee button
    And user enter firstname and lastname
    When user click on save button
      Then employee is added successfully

  @withPtID
  Scenario: Add employee with ID
    When user click on PIM option
    And user enters employee ID number
    And user click on search button
    Then user will be able to find patient record
    Then employee is added successfully

    @invalidEmSub
    Scenario: invalid employee submit
      When user click on PIM option
      And user click on Add Employee button
      And user click on save button
      Then user will get an error message








