Feature: Sample feature to open google and validate title

  Background: Set up test data
    Given I setup test data
      | GoogleUrl     | https://www.google.com                      |
      | GoogleTitle   | Google                                      |
      | FormUrl       | https://practice.expandtesting.com/register |
      | Username      | Random Number:10                            |
      | Password      | Test@1234                                   |
      | UsernameId    | username                                    |
      | PasswordId    | password                                    |
      | ConfirmPassId | confirmPassword                             |

  Scenario: Open google and validate title
    Given I open the browser
    When I navigate to "GoogleUrl"
    Then the page title should be "GoogleTitle"

  Scenario: Form validation
    Given I open the browser
    When I navigate to "FormUrl"
    And I enter "Username" on element having id "UsernameId"
    And I enter "Password" on element having id "PasswordId"
    And I enter "Password" on element having id "ConfirmPassId"
    And I click on submit button
    Then I should see a success message




