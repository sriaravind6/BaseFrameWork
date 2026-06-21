Feature: Login.feature

  @Login
  Scenario: use login to application
    Given user launch bowser and open the "ACU"
    When user enter "user1" and "pass1"
    Then user navigate to dashboard page

