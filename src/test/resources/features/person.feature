Feature: Person API

  Scenario: Get all persons
    Given the application is running
    When I request GET "/api/persons"
    Then I should see at least 2 persons
