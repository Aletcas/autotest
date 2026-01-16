Feature: Debug Tests

  @debug
  Scenario: Debug logo selector
    Given I open the website
    And I debug the logo test
    Then check if page object works