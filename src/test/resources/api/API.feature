Feature: API checks

  Background: Set up test data
    Given I setup test data
      | HealthCheckUrl     | https://practice.expandtesting.com/notes/api/health-check   |
      | RegisterUrl        | https://practice.expandtesting.com/notes/api/users/register |
      | HealthCheckMessage | Notes API is Running                                        |
      | RegisterMessage    | User account created successfully                           |
      | Email              | Random Email                                                |
      | Name               | Random Number:10                                            |
      | Password           | Test@12345                                                  |
      | StatusCode200      | 200                                                         |
      | StatusCode201      | 201                                                         |

  Scenario: API Health Check
    And I make api call to "HealthCheckUrl" with method "GET"
    And I validate the response status code is "StatusCode200"
    And I validate the response body has "message" as "HealthCheckMessage"

  Scenario: API Post request
    Given I set api params as
      | email    | Email    |
      | name     | Name     |
      | password | Password |
    And I make api call to "RegisterUrl" with method "POST"
    And I validate the response status code is "StatusCode201"
    And I validate the response body has "message" as "RegisterMessage"





