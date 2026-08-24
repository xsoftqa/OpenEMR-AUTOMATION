Feature: OpenEMR Dashboard Navigation
  As a logged-in healthcare provider
  I want to navigate through the OpenEMR dashboard
  So that I can access different modules and features

  Background:
    Given the user is on the OpenEMR login page
    When the user logs in with valid credentials
    Then the user should be successfully logged in

  @smoke @dashboard
  Scenario: View dashboard after successful login
    Then the user should see the dashboard

  @dashboard @navigation
  Scenario: Navigate to Calendar module
    When the user navigates to Calendar
    Then the current URL should contain "calendar"

  @dashboard @navigation
  Scenario: Navigate to Patient module
    When the user navigates to Patient
    Then the current URL should contain "patient"

  @dashboard @navigation
  Scenario: Navigate to Reports module
    When the user navigates to Reports
    Then the current URL should contain "reports"

  @dashboard @logout
  Scenario: Logout from application
    When the user logs out from the application
    Then the user should be redirected to login page
