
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

    # ************************ PATIENT NEW SEARCH USER STORIES STARTS FROM HERE ***********************************

  @ViewDeceased
  Scenario: View Deceased Patient Information
    Given I am logged into OpenEMR as "admin" with password "pass"
    When I click on the Patient menu and select New Search sub-menu
    And I enter "Phil" in the Firstname field
    And Click on the “Search” button
    And I select "Belford, Phil"
    Then I should see the “Medical Record Dashboard - Phil Belford" open
    When I click on the “Pencil” icon on the right side of the “Demographic” link
    Then I should see the “Edit Current Patient” page
    And I click on the "Misc" link
    Then I should be able to view "Date Deceased" and "Reason Deceased" fields

  Scenario: Add Deceased Patient Information
    Given I am logged into OpenEMR as "admin" with password "pass"
    When I click on the Patient menu and select New Search sub-menu
    And I enter “Belford” in the Firstname field
    And Click on the “Search” button
    And I select “Belford, Phil”
    Then I should see the “Medical Record Dashboard - Phil Belford" open
    When I click on the “Pencil” icon on the right side of the “Demographic” link
    Then I should see the “Edit Current Patient” page
    And I fill in the "Date Deceased" field
    And I fill in the "Reason Deceased" field
    And I click on the “Save” button
    Then the patient's deceased information should be saved successfully

  Scenario: Update Deceased Patient Information
    Given I am logged into OpenEMR as "admin" with password "pass"
    When I search for a deceased patient
    And I navigate to the patient's profile
    And I edit the "Date Deceased" field
    And I edit the "Reason Deceased" field
    And I save the changes
    Then the patient's deceased information should be updated successfully

  Scenario: Remove Deceased Status from Patient
    Given I am logged into OpenEMR as "admin" with password "pass"
    When I search for a deceased patient
    And I navigate to the patient's profile
    And I clear the "Date Deceased" and "Reason Deceased" fields
    And I save the changes
    Then the patient should no longer be marked as deceased
