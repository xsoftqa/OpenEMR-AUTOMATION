package com.openemr.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;

public class PatientNewSearchPage extends BasePage{
    @FindBy(xpath = "//*[@id='mainMenu']/div/div[6]/div/div")
    private WebElementFacade patientMenu;

    @FindBy(xpath = "//*[@id='mainMenu']/div/div[6]/div/ul/li[1]/div")
    private WebElementFacade patientNewSearch;

    @FindBy(id = "//*[@id=\"form_fname\"]")
    private WebElementFacade patientSearchFirstNameField;

    @FindBy(id = "search")
    private WebElementFacade patientSearchButton;

    // Helper method to resolve the dynamic element at runtime
    private WebElementFacade getPatientRowByFullName(String fullName) {
        return findBy("//table//td[contains(normalize-space(), '" + fullName + "')]");
    }

    @FindBy(xpath = "//*[@id='container_div']/nav[1]/span")
    private WebElementFacade patientMedicalRecordDashboardLabel;

    @FindBy(xpath = "//*[@id='container_div']/div/div[2]/div[5]/section[1]/div/h6/span/a/i")
    private WebElementFacade patientDemographicEditButton;

    @FindBy(xpath = "//*[@id='DEM']/div/div[1]/div[1]/h2")
    private WebElementFacade patientDemographicEditLabel;

    @FindBy(id = "header_tab_Misc")
    private WebElementFacade patientDemographicMiscTab;

    @FindBy(id = "form_deceased_date")
    private WebElementFacade patientDemographicMiscDateDeceased;

    @FindBy(id = "form_deceased_reason")
    private WebElementFacade patientDemographicMiscReason;

    @FindBy(id = "submit_btn")
    private WebElementFacade patientDemographicMiscSaveButton;

    @FindBy(xpath = "//*[@id='container_div']/div/div[2]/div[5]/section[1]/div/div/strong")
    private WebElementFacade patientDeceasedInfo;

    @FindBy(xpath = "//*[@id=\"form_drivers_license\"]")
    private WebElementFacade patientSearchLicenseIdField;

    //Shared Steps

    @Step("Click On Patient")
    public void clickOnPatient() {
        patientMenu.click();
        waitABit(3000);
    }

    @Step("Click On New/Search")
    public void clickOnNewSearch() {
        patientNewSearch.click();
        waitABit(3000);
    }

    @Step("Input Patient First Name")
    public void inputPatientFirstName(String firstName) {
        waitForPageToLoad();
        patientSearchFirstNameField.type(firstName);
        waitABit(3000);
    }

    @Step("Click Search Button")
    public void clickOnSearchButton() {
        patientSearchButton.click();
        waitABit(3000);
    }


    @Step("Patient Record Should be Displayed")
    public void patientRecordShouldBeDisplayed(String fullName) {
        waitForPageToLoad();

        // Resolves the dynamic element inside the method block
        WebElementFacade patientRow = getPatientRowByFullName(fullName);

        patientRow.shouldBeVisible();
        patientRow.click();
    }

    @Step("Patient Medical Record Opens")
    public void patientMedicalRecordOpens(String expectedTitle) {
        waitForPageToLoad();
        patientMedicalRecordDashboardLabel.isDisplayed(); // Assertion to be created
        patientMedicalRecordDashboardLabel.shouldContainText(expectedTitle);
    }

    @Step("Click Demographic Edit Button")
    public void clickDemographicEditButton() {
        patientDemographicEditButton.shouldBeVisible();
        patientDemographicEditButton.click();
    }

    @Step("Demographic Tab Opens")
    public void demographicTabOpens() {
        waitForPageToLoad();
        patientDemographicEditLabel.isDisplayed(); // Assertion to be created
    }

    @Step("Click Misc Tab")
    public void clickMiscTab() {
        patientDemographicMiscTab.shouldBeVisible();
        patientDemographicMiscTab.click();
    }

    @Step("Click the Save Button")
    public void clickSaveButton() {
        patientDemographicMiscSaveButton.shouldBeVisible();
        patientDemographicMiscSaveButton.click();
    }

    @Step("Deceased Information is Displayed")
    public void deceasedInformationIsDisplayed() {
        patientDeceasedInfo.shouldBeVisible();
    }

    //Scenario 1 - Date Deceased and Reason Deceased is visible

    @Step("Date Deceased is Visible")
    public void dateDeceasedIsVisible()  {
        patientDemographicMiscDateDeceased.shouldBeVisible();
    }

    @Step("Reason Deceased is Visible")
    public void reasonDeceasedIsVisible()  {
        patientDemographicMiscReason.shouldBeVisible();
    }


    //Scenario 2 - Input Date Deceased and Reason Deceased

    @Step("Input Date Deceased")
    public void inputDateDeceased()  {
        patientDemographicMiscDateDeceased.type("2024-05-20");
    }

    @Step("Input Reason Deceased")
    public void inputReasonDeceased() {
        patientDemographicMiscReason.type("Cancer");
    }

    //Scenario 3 - Edit Date Deceased and Reason Deceased

    @Step("Update Date Deceased")
    public void updateDateDeceased()  {
        patientDemographicMiscDateDeceased.type("2025-12-02");
    }

    @Step("Update Reason Deceased")
    public void updateReasonDeceased() {
        patientDemographicMiscReason.type("Embolism");
    }

    //Scenario 4 - Remove Date Deceased and Reason Deceased

    @Step("Remove Date Deceased")
    public void removeDateDeceased()  {
        patientDemographicMiscDateDeceased.clear();
    }

    @Step("Remove Reason Deceased")
    public void removeReasonDeceased() {
        patientDemographicMiscReason.clear();
    }
}
