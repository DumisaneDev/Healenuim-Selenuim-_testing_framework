Feature: Healenium Self-Healing Demo

  Scenario: Verify self-healing when locator changes
    Given I am on the Healenium demo page
    When I click the test button
    And I click the generate button to change locators
    Then I click the test button
    And the test should pass despite changes
