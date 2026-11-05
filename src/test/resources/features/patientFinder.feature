
Feature: Patient Functionality


  Scenario: Patient Finder
    Given I am a OpenEMR user
    When I navigated to the main dashboard
    And I Click on the Finder menu
    Then I should see a new Patient Finder tab after the Message Center tab

  @PatientFinder
  Scenario: Patient List
    Given I am on the default Patient List tab
    Then the Patient List should be the default tab
    And I should see the "Search:" text box
    And I should see the following labels:
      | Search by Name          |
      | Search by Home Phone    |
      | Search by SSN           |
      | Search by Date of Birth |
      | Search by External ID   |
    And I should see the Patient List with the following columns:
      | Full Name     |
      | Home Phone    |
      | SSN           |
      | Date of Birth |
      | External ID   |
    And I should see the list of Patient from the Database
    And I should see the "Open in New Browser Tab" and "Search with exact method" check boxes
    And I should see "Showing 1 to N number of entries" label
    And I should see the “Previous” and “Next”

  Scenario: Recent Patients
    Given I am on the default Patient List tab
    When I Click on the “Recent Patients” tab
    Then I should see “No recent patients” message on the “Recent Patients” tab or I should see a list of recent patients