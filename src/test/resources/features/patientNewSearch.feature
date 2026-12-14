@RegressionTest
Feature: Manage Patients Miscellaneous Information
  As a healthcare provider
  I want to be able to manage patients' Miscellaneous information
  So that I can accurately maintain patient records and provide appropriate care.

  @ViewDeceased
  Scenario: View Deceased Patient Information
    Given I am logged into OpenEMR as "admin" with password "pass"
    When I click on the Patient menu and select New Search sub-menu
    And I enter “Phil” in the Firstname field
    And Click on the “Search” button
    And I select “Belford, Phil”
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
