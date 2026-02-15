Feature: Service NSW Stamp Duty Calculator

  Scenario Outline: Calculate stamp duty successfully
    Given I open the Service NSW stamp duty page
    When I click the Check online button
    Then I should land on the Revenue NSW calculator page
    When I select "Yes" and enter vehicle amount <amount>
    And I click Calculate
    Then the calculation popup should be displayed
    Examples:
      | amount  |
      | "45000" |
