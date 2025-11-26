Feature: Login functionality with Cucumber

  # Tag example
  @Smoke
  Scenario: Valid login using parameterization
    Given I am on the orangehrm login page
    When I enter username "Admin" and password "admin123"
    And I click login
    Then I should land on the products page
    @Regression
  Scenario: Login with multiple users using DataTable
    Given I am on the SauceDemo login page
    When I enter the following users
      | username       | password     |
      | Admin          | admin123     |
      | locked_out_user| secret_sauce |
    Then I should land on the products page