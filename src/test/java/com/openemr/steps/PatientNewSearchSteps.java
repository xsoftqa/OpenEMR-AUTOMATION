package com.openemr.steps;

import com.openemr.pages.LoginPage;
import com.openemr.pages.PatientNewSearchPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class PatientNewSearchSteps {
    private LoginPage loginPage;
    private PatientNewSearchPage patientNewSearchPage;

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
        patientNewSearchPage.clickOnPatient();
        patientNewSearchPage.clickOnNewSearch();
    }

    @And("I enter {string} in the Firstname field")
    public void iEnterTheFirstnameField(String firstName) {
        patientNewSearchPage.inputPatientFirstName(firstName);
    }

    @And("Click on the “Search” button")
    public void clickOnTheSearchButton() {
        patientNewSearchPage.clickOnSearchButton();
    }

    @And("I select “Belford, Phil”")
    public void iSelectPatientFullName(String fullName) {
        patientNewSearchPage.patientRecordShouldBeDisplayed(fullName);
    }

    @Then("I should see the “Medical Record Dashboard - Phil Belford\" open")
    public void iShouldSeeTheMedicalRecordDashboardForThePatient(String expectedTitle) {
        patientNewSearchPage.patientMedicalRecordOpens(expectedTitle);
    }

    //Scenario 2

    @When("I click on the “Pencil” icon on the right side of the “Demographic” link")
    public void iClickOnThePencilIconOnTheRightSideOfTheDemographicLink() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @Then("I should see the “Edit Current Patient” page")
    public void iShouldSeeTheEditCurrentPatientPage() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @And("I click on the {string} link")
    public void iClickOnTheLink(String arg0) {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @Then("I should be able to view {string} and {string} fields")
    public void iShouldBeAbleToViewAndFields(String arg0, String arg1) {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @And("I fill in the {string} field")
    public void iFillInTheField(String arg0) {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @And("I click on the “Save” button")
    public void iClickOnTheSaveButton() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    //Scenario 3
    
    @Then("the patient's deceased information should be saved successfully")
    public void thePatientSDeceasedInformationShouldBeSavedSuccessfully() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @When("I search for a deceased patient")
    public void iSearchForADeceasedPatient() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @And("I navigate to the patient's profile")
    public void iNavigateToThePatientSProfile() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @And("I edit the {string} field")
    public void iEditTheField(String arg0) {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @And("I save the changes")
    public void iSaveTheChanges() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @Then("the patient's deceased information should be updated successfully")
    public void thePatientSDeceasedInformationShouldBeUpdatedSuccessfully() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }


    //Scenario 4

    @And("I clear the {string} and {string} fields")
    public void iClearTheAndFields(String arg0, String arg1) {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @Then("the patient should no longer be marked as deceased")
    public void thePatientShouldNoLongerBeMarkedAsDeceased() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

}
