Feature: OrangeHRM Login

 Scenario: Valid Login

    Given User launches Chrome browser
    When User opens OrangeHRM application
    And User enters valid username
    And User enters valid password
    And User clicks Login button
    Then Dashboard should be displayed