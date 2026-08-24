Feature: OpenEMR Login Functionality
  As a healthcare provider
  I want to login to OpenEMR system
  So that I can access patient management features

  Background:
    Given the user is on the OpenEMR login page

  @smoke @login
  Scenario: Successful login with valid credentials
    When the user logs in with username "admin" and password "pass"
    Then the user should be successfully logged in
    And the user should see the dashboard

  @smoke @login
  Scenario: Successful login using system properties
    When the user logs in with valid credentials
    Then the user should be successfully logged in
    And the user should see the dashboard

  @negative @login
  Scenario: Login with invalid username
    When the user logs in with username "invalid_user" and password "pass"
    Then the login should be unsuccessful
    And the user should remain on the login page

  @negative @login
  Scenario: Login with invalid password
    When the user logs in with username "admin" and password "invalid_pass"
    Then the login should be unsuccessful
    And the user should remain on the login page

  @negative @login
  Scenario: Login with empty credentials
    When the user logs in with username "" and password ""
    Then the login should be unsuccessful
    And the user should remain on the login page

  @negative @login
  Scenario: Login with invalid credentials
    When the user logs in with invalid credentials
    Then the login should be unsuccessful
    And the user should remain on the login page

  @login
  Scenario: Clear login form
    When the user enters username "test_user"
    And the user enters password "test_pass"
    And the user clears the login form
    When the user logs in with valid credentials
    Then the user should be successfully logged in

  Scenario Outline: Login with different credential combinations
    When the user logs in with username "<username>" and password "<password>"
    Then the login should be <result>
    Examples:
      | username | password | result       |
      | admin    | pass     | successful   |
      | admin    | wrong    | unsuccessful |
      | wrong    | pass     | unsuccessful |
      | ""       | ""       | unsuccessful |
