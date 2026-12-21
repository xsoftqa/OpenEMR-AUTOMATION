package com.openemr.steps;

import com.openemr.pages.LoginPage;
import com.openemr.pages.PatientPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

import static org.assertj.core.api.Assertions.assertThat;

public class PatientFinderSteps {

    @Steps
    private LoginPage loginPage;

    @Steps
    private PatientPage patientPage;

    @Given("I am a OpenEMR user")
    public void iAmAnOpenEMRUser() {
        loginPage.navigateToLoginPage();
        String username = System.getProperty("test.username", "receptionist");
        String password = System.getProperty("test.password", "receptionist");
        loginPage.loginWith(username, password);
        assertThat(loginPage.isLoginSuccessful())
                .as("User should be successfully logged in")
                .isTrue();
    }

    @When("I navigated to the main dashboard")
    public void iNavigatedToTheMainDashboard() {
        assertThat(loginPage.isLoginSuccessful())
                .as("User should be on the main dashboard")
                .isTrue();
    }

    @And("I Click on the Finder menu")
    public void iClickOnTheFinderMenu() {
        patientPage.clickFinderMenu();
    }

    @Then("I should see a new Patient Finder tab after the Message Center tab")
    public void iShouldSeeANewPatientFinderTabAfterTheMessageCenterTab() {
        assertThat(patientPage.isPatientFinderTabVisibleAfterMessageCenter())
                .as("Patient Finder tab should be visible after Message Center tab")
                .isTrue();
    }

    @Given("I am on the default Patient List tab")
    public void iAmOnTheDefaultPatientListTab() {
        loginPage.navigateToLoginPage();
        String username = System.getProperty("test.username", "receptionist");
        String password = System.getProperty("test.password", "receptionist");
        loginPage.loginWith(username, password);
        assertThat(loginPage.isLoginSuccessful())
                .as("User should be successfully logged in")
                .isTrue();
        patientPage.clickFinderMenu();
    }

    @Then("the Patient List should be the default tab")
    public void thePatientListShouldBeTheDefaultTab() {
        assertThat(patientPage.isPatientListTabActive())
                .as("Patient List should be the default active tab")
                .isTrue();
    }

    @And("I should see the {string} text box")
    public void iShouldSeeTheTextBox(String label) {
        assertThat(patientPage.isSearchTextBoxVisible())
                .as("Search text box should be visible")
                .isTrue();
    }

    @And("I should see the following labels:")
    public void iShouldSeeTheFollowingLabels(DataTable dataTable) {
        dataTable.asList().forEach(label ->
                assertThat(patientPage.isLabelVisible(label))
                        .as("Label should be visible: " + label)
                        .isTrue()
        );
    }

    @And("I should see the Patient List with the following columns:")
    public void iShouldSeeThePatientListWithTheFollowingColumns(DataTable dataTable) {
        dataTable.asList().forEach(column ->
                assertThat(patientPage.isColumnHeaderVisible(column))
                        .as("Column header should be visible: " + column)
                        .isTrue()
        );
    }

    @And("I should see the list of Patient from the Database")
    public void iShouldSeeTheListOfPatientFromTheDatabase() {
        assertThat(patientPage.hasPatientEntries())
                .as("Patient list should have entries from the database")
                .isTrue();
    }

    @And("I should see the {string} and {string} check boxes")
    public void iShouldSeeTheAndCheckBoxes(String checkbox1, String checkbox2) {
        assertThat(patientPage.isOpenInNewTabCheckboxVisible())
                .as("\"" + checkbox1 + "\" checkbox should be visible")
                .isTrue();
        assertThat(patientPage.isExactSearchCheckboxVisible())
                .as("\"" + checkbox2 + "\" checkbox should be visible")
                .isTrue();
    }

    @And("I should see {string} label")
    public void iShouldSeeLabel(String label) {
        assertThat(patientPage.isShowingEntriesLabelVisible())
                .as("\"" + label + "\" label should be visible")
                .isTrue();
    }

    @And("I should see the {string} and {string}")
    public void iShouldSeeTheAnd(String previous, String next) {
        assertThat(patientPage.isPreviousButtonVisible())
                .as("\"" + previous + "\" button should be visible")
                .isTrue();
        assertThat(patientPage.isNextButtonVisible())
                .as("\"" + next + "\" button should be visible")
                .isTrue();
    }

    @When("I Click on the {string} tab")
    public void iClickOnTheTab(String tabName) {
        patientPage.clickRecentPatientsTab();
    }

    @Then("I should see {string} message on the {string} tab or I should see a list of recent patients")
    public void iShouldSeeMessageOnTheTabOrIShouldSeeAListOfRecentPatients(String message, String tabName) {
        boolean noRecentPatients = patientPage.isNoRecentPatientsMessageVisible();
        boolean hasRecentPatients = patientPage.hasRecentPatientEntries();
        assertThat(noRecentPatients || hasRecentPatients)
                .as("Should show either 'No recent patients' message or a list of recent patients on the " + tabName + " tab")
                .isTrue();
    }

    // ************************** PATIENT NEW SEARCH STARTS HERE *****************************

    @Given("I am logged into OpenEMR as {string} with password {string}")
    public void iAmLoggedIntoOpenEMRAsWithPassword(String username, String password) {
        // Leverages the same unified login for OpenEMR scenario
        loginPage.navigateToLoginPage();
        //String username = System.getProperty("demo.username", "receptionist");
        //String password = System.getProperty("demo.password", "receptionist");
        loginPage.loginWith(username, password);
        assertThat(loginPage.isLoginSuccessful())
                .as("User should be successfully logged in")
                .isTrue();
    }

    @When("I click on the Patient menu and select New Search sub-menu")
    public void iClickOnThePatientMenuAndSelectNewSearchSubMenu() {
        patientPage.clickOnPatient();
        patientPage.clickOnNewSearch();
    }

    @And("I enter {string} in the Firstname field")
    public void iEnterTheFirstnameField(String firstName) {
        patientPage.inputPatientFirstName(firstName);
    }

    @And("Click on the \"Search\" button")
    public void clickOnTheSearchButton() {
        patientPage.clickOnSearchButton();
    }

    @And("I select {string}")
    public void iSelectPatientFullName(String fullName) {
        patientPage.patientRecordShouldBeDisplayed(fullName);
    }

    @Then("I should see the {string} open")
    public void iShouldSeeTheMedicalRecordDashboardForThePatient(String expectedTitle) {
        patientPage.patientMedicalRecordOpens(expectedTitle);
    }

    // ************************** SCENARIO 2: EDIT PATIENT DEMOGRAPHICS *****************************

    @When("I click on the \"Pencil\" icon on the right side of the \"Demographic\" link")
    public void iClickOnThePencilIconOnTheRightSideOfTheDemographicLink() {
        patientPage.clickDemographicEditButton();
    }

    @Then("I should see the \"Edit Current Patient\" page")
    public void iShouldSeeTheEditCurrentPatientPage() {
        patientPage.demographicTabOpens();
    }

    @And("I click on the {string} link")
    public void iClickOnTheLink(String tabName) {
        if ("Misc".equalsIgnoreCase(tabName)) {
            patientPage.clickMiscTab();
        }
    }

    @Then("I should be able to view {string} and {string} fields")
    public void iShouldBeAbleToViewAndFields(String field1, String field2) {
        if ("Date Deceased".equalsIgnoreCase(field1)) {
            patientPage.dateDeceasedIsVisible();
        }
        if ("Reason Deceased".equalsIgnoreCase(field2)) {
            patientPage.reasonDeceasedIsVisible();
        }
    }

    @And("I fill in the {string} field")
    public void iFillInTheField(String fieldName) {
        if ("Date Deceased".equalsIgnoreCase(fieldName)) {
            patientPage.inputDateDeceased();
        } else if ("Reason Deceased".equalsIgnoreCase(fieldName)) {
            patientPage.inputReasonDeceased();
        }
    }

    @And("I click on the \"Save\" button")
    public void iClickOnTheSaveButton() {
        patientPage.clickSaveButton();
    }

    // ************************** SCENARIO 3: UPDATE DECEASED PATIENT INFORMATION *****************************

    @Then("the patient's deceased information should be saved successfully")
    public void thePatientSDeceasedInformationShouldBeSavedSuccessfully() {
        patientPage.deceasedInformationIsDisplayed();
    }

    @When("I search for a deceased patient")
    public void iSearchForADeceasedPatient() {
        patientPage.clickOnPatient();
        patientPage.clickOnNewSearch();
        // Search for a known deceased patient
        patientPage.inputPatientFirstName("Phil");
        patientPage.clickOnSearchButton();
    }

    @And("I navigate to the patient's profile")
    public void iNavigateToThePatientSProfile() {
        patientPage.patientRecordShouldBeDisplayed("Belford, Phil");
        patientPage.patientMedicalRecordOpens("Medical Record Dashboard");
    }

    @And("I edit the {string} field")
    public void iEditTheField(String fieldName) {
        patientPage.clickDemographicEditButton();
        patientPage.demographicTabOpens();
        patientPage.clickMiscTab();
        
        if ("Date Deceased".equalsIgnoreCase(fieldName)) {
            patientPage.updateDateDeceased();
        } else if ("Reason Deceased".equalsIgnoreCase(fieldName)) {
            patientPage.updateReasonDeceased();
        }
    }

    @And("I save the changes")
    public void iSaveTheChanges() {
        patientPage.clickSaveButton();
    }

    @Then("the patient's deceased information should be updated successfully")
    public void thePatientSDeceasedInformationShouldBeUpdatedSuccessfully() {
        patientPage.deceasedInformationIsDisplayed();
    }

    // ************************** SCENARIO 4: CLEAR DECEASED PATIENT INFORMATION *****************************

    @And("I clear the {string} and {string} fields")
    public void iClearTheAndFields(String field1, String field2) {
        patientPage.clickDemographicEditButton();
        patientPage.demographicTabOpens();
        patientPage.clickMiscTab();
        
        if ("Date Deceased".equalsIgnoreCase(field1)) {
            patientPage.removeDateDeceased();
        }
        if ("Reason Deceased".equalsIgnoreCase(field2)) {
            patientPage.removeReasonDeceased();
        }
    }

    @Then("the patient should no longer be marked as deceased")
    public void thePatientShouldNoLongerBeMarkedAsDeceased() {
        // Verify that deceased information is no longer displayed
        assertThat(patientPage.isDeceasedInformationCleared())
                .as("Patient should no longer be marked as deceased")
                .isFalse();
    }

}