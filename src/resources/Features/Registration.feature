Feature: Registration.feature

  @Smoke
  Scenario: use create an account
    Given user launch bowser and open the "AHApp"
    When user create an account from home page
