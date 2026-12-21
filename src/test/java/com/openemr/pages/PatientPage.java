package com.openemr.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;

import java.util.List;

public class PatientPage extends BasePage {

    // Top navigation - Finder menu (rendered as div.menuLabel via Knockout)

    @FindBy(xpath = "//div[contains(@class,'menuLabel') and normalize-space()='Finder']")
    private WebElementFacade finderMenu;

    // Patient Finder tab - the tabSpan div containing the finder iframe title
    // The tab title span inside div.tabSpan; iframe has name="fin"
    @FindBy(xpath = "//div[contains(@class,'tabSpan')]//span[contains(@class,'tabTitle') and not(contains(@class,'tabHidden'))]")
    private List<WebElementFacade> tabTitles;

    // Finder iframe (name="fin" set by Knockout iframeName binding)
    @FindBy(css = "iframe[name='fin']")
    private WebElementFacade finderIframe;

    // Messages iframe (name="msg")
    @FindBy(css = "iframe[name='msg']")
    private WebElementFacade messagesIframe;

    @FindBy(css = ".navbar-brand.mb-0.h1")
    private WebElementFacade patientFinder;


    // ********************** PATIENT NEW SEARCH STARTS HERE ****************************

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

    // ********************** PATIENT NEW SEARCH ENDS HERE ****************************


    @Step("Click on Finder menu")
    public void clickFinderMenu() {
        waitForElementToBeClickable(finderMenu);
        finderMenu.click();
        // Wait for the finder iframe to be present in the DOM
        waitFor(finderIframe).waitUntilPresent();
    }

    @Step("Check Patient Finder tab is visible after Message Center tab")
    public boolean isPatientFinderTabVisibleAfterMessageCenter() {
        // The finder iframe (name="fin") should be present after clicking Finder
        // Messages iframe (name="msg") should already exist as a default tab
        // Verify fin iframe exists and msg iframe exists, and msg comes before fin in DOM
        if (!finderIframe.isPresent()) return false;
        List<WebElementFacade> iframes = findAll(By.cssSelector("iframe[name='msg'], iframe[name='fin']"));
        int msgIndex = -1, finIndex = -1;
        for (int i = 0; i < iframes.size(); i++) {
            String name = iframes.get(i).getAttribute("name");
            if ("msg".equals(name)) msgIndex = i;
            if ("fin".equals(name)) finIndex = i;
        }
        return finIndex > msgIndex && finIndex >= 0;
    }

    @Step("Check Patient List tab is the default active tab")
    public boolean isPatientListTabActive() {
        // Switch to finder iframe and check for Patient List tab
        getDriver().switchTo().frame(getDriver().findElement(By.cssSelector("iframe[name='fin']")));
        try {
            WebElementFacade patientListTab = find(By.xpath("//a[normalize-space()='Patient List']"));
            boolean active = patientListTab.getAttribute("class") != null &&
                    patientListTab.getAttribute("class").contains("active");
            if (!active) {
                // check parent li
                active = patientListTab.findBy(By.xpath("./..")).getAttribute("class").contains("active");
            }
            return active;
        } finally {
            getDriver().switchTo().defaultContent();
        }
    }

    @Step("Click on Recent Patients tab")
    public void clickRecentPatientsTab() {
        getDriver().switchTo().frame(getDriver().findElement(By.cssSelector("iframe[name='fin']")));
        try {
            WebElementFacade recentTab = find(By.xpath("//a[normalize-space()='Recent Patients']"));
            waitFor(recentTab).waitUntilClickable();
            recentTab.click();
            waitFor(3).seconds();
        } finally {
            getDriver().switchTo().defaultContent();
        }
    }

    @Step("Check Search text box is visible")
    public boolean isSearchTextBoxVisible() {
        getDriver().switchTo().frame(getDriver().findElement(By.cssSelector("iframe[name='fin']")));
        try {
            return find(By.xpath("//input[@type='search'] | //input[contains(@id,'search')]")).isVisible();
        } finally {
            getDriver().switchTo().defaultContent();
        }
    }

    @Step("Check label is visible: {0}")
    public boolean isLabelVisible(String labelText) {
        getDriver().switchTo().frame(getDriver().findElement(By.cssSelector("iframe[name='fin']")));
        try {
            return find(By.xpath("//label[normalize-space()='" + labelText + "']")).isVisible();
        } finally {
            getDriver().switchTo().defaultContent();
        }
    }

    @Step("Check column header is visible: {0}")
    public boolean isColumnHeaderVisible(String columnText) {
        getDriver().switchTo().frame(getDriver().findElement(By.cssSelector("iframe[name='fin']")));
        try {
            return find(By.xpath("//th[normalize-space()='" + columnText + "']")).isVisible();
        } finally {
            getDriver().switchTo().defaultContent();
        }
    }

    @Step("Check patient list has entries")
    public boolean hasPatientEntries() {
        getDriver().switchTo().frame(getDriver().findElement(By.cssSelector("iframe[name='fin']")));
        try {
            List<WebElementFacade> rows = findAll(By.xpath(
                    "//table[contains(@id,'patientList') or contains(@class,'dataTable')]//tbody//tr[not(contains(@class,'dataTables_empty'))]"));
            return !rows.isEmpty();
        } finally {
            getDriver().switchTo().defaultContent();
        }
    }

    @Step("Check Open in New Browser Tab checkbox is visible")
    public boolean isOpenInNewTabCheckboxVisible() {
        getDriver().switchTo().frame(getDriver().findElement(By.cssSelector("iframe[name='fin']")));
        try {
            return find(By.xpath("//*[contains(text(),'Open in New Browser Tab')]")).isVisible();
        } finally {
            getDriver().switchTo().defaultContent();
        }
    }

    @Step("Check Search with exact method checkbox is visible")
    public boolean isExactSearchCheckboxVisible() {
        getDriver().switchTo().frame(getDriver().findElement(By.cssSelector("iframe[name='fin']")));
        try {
            return find(By.xpath("//*[contains(text(),'Search with exact method')]")).isVisible();
        } finally {
            getDriver().switchTo().defaultContent();
        }
    }

    @Step("Check showing entries label is visible")
    public boolean isShowingEntriesLabelVisible() {
        getDriver().switchTo().frame(getDriver().findElement(By.cssSelector("iframe[name='fin']")));
        try {
            return find(By.xpath("//*[contains(@class,'dataTables_info') or contains(@id,'patientList_info')]")).isVisible();
        } finally {
            getDriver().switchTo().defaultContent();
        }
    }

    @Step("Check Previous button is visible")
    public boolean isPreviousButtonVisible() {
        getDriver().switchTo().frame(getDriver().findElement(By.cssSelector("iframe[name='fin']")));
        try {
            return find(By.xpath("//*[contains(@class,'paginate_button') and normalize-space()='Previous']")).isVisible();
        } finally {
            getDriver().switchTo().defaultContent();
        }
    }

    @Step("Check Next button is visible")
    public boolean isNextButtonVisible() {
        getDriver().switchTo().frame(getDriver().findElement(By.cssSelector("iframe[name='fin']")));
        try {
            return find(By.xpath("//*[contains(@class,'paginate_button') and normalize-space()='Next']")).isVisible();
        } finally {
            getDriver().switchTo().defaultContent();
        }
    }

    @Step("Check No recent patients message is visible")
    public boolean isNoRecentPatientsMessageVisible() {
        getDriver().switchTo().frame(getDriver().findElement(By.cssSelector("iframe[name='fin']")));
        try {
            return find(By.xpath("//*[contains(text(),'No recent patients')]")).isVisible();
        } finally {
            getDriver().switchTo().defaultContent();
        }
    }

    @Step("Check recent patients list is visible")
    public boolean hasRecentPatientEntries() {
        getDriver().switchTo().frame(getDriver().findElement(By.cssSelector("iframe[name='fin']")));
        try {
            List<WebElementFacade> rows = findAll(By.xpath(
                    "//table[contains(@id,'recentPatients') or contains(@class,'dataTable')]//tbody//tr[not(contains(@class,'dataTables_empty'))]"));
            return !rows.isEmpty();
        } finally {
            getDriver().switchTo().defaultContent();
        }
    }

    // ********************** PATIENT NEW SEARCH STARTS HERE ****************************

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

    @Step("Is Decease information Cleared")
    public boolean isDeceasedInformationCleared() {
        return !patientDeceasedInfo.isVisible() || patientDeceasedInfo.getText().isEmpty();
    }


}
