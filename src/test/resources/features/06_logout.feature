@LogoutSuccess
Feature: User Logout

  Background:
    Given the user is on the login page
    When the user enters a username as "standard_user"
    And the user enters a password as "secret_sauce"
    And clicks on the login button
    Then the user should see a successful login message

  @order6
  @ValidLogout
  Scenario: Successful logout
    When the user clicks on the logout button
    Then the user should see a logout success message
