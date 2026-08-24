package com.openemr.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {
    
    @FindBy(css = ".navbar-brand")
    private WebElementFacade openEmrLogo;
    
    @FindBy(css = ".navbar-nav .dropdown-toggle")
    private WebElementFacade userDropdown;
    
    @FindBy(css = "a[href*='logout.php']")
    private WebElementFacade logoutLink;
    
    @FindBy(css = ".main-header")
    private WebElementFacade mainHeader;
    
    @FindBy(css = ".content-wrapper")
    private WebElementFacade contentWrapper;
    
    @FindBy(css = ".sidebar-menu")
    private WebElementFacade sidebarMenu;
    
    @FindBy(css = "a[href*='calendar']")
    private WebElementFacade calendarLink;
    
    @FindBy(css = "a[href*='patient_file']")
    private WebElementFacade patientLink;
    
    @FindBy(css = "a[href*='reports']")
    private WebElementFacade reportsLink;
    
    public DashboardPage(WebDriver driver) {
        super(driver);
    }
    
    public DashboardPage() {
        super();
    }
    
    @Step("Check if dashboard is displayed")
    public boolean isDashboardDisplayed() {
        waitForPageToLoad();
        return contentWrapper.isVisible() && sidebarMenu.isVisible();
    }
    
    @Step("Check if user is logged in")
    public boolean isUserLoggedIn() {
        return userDropdown.isVisible() && !getCurrentUrl().contains("login.php");
    }
    
    @Step("Click on user dropdown")
    public void clickUserDropdown() {
        waitForElementToBeClickable(userDropdown);
        userDropdown.click();
    }
    
    @Step("Logout from application")
    public void logout() {
        clickUserDropdown();
        waitForElementToBeClickable(logoutLink);
        logoutLink.click();
    }
    
    @Step("Navigate to Calendar")
    public void navigateToCalendar() {
        waitForElementToBeClickable(calendarLink);
        calendarLink.click();
    }
    
    @Step("Navigate to Patient")
    public void navigateToPatient() {
        waitForElementToBeClickable(patientLink);
        patientLink.click();
    }
    
    @Step("Navigate to Reports")
    public void navigateToReports() {
        waitForElementToBeClickable(reportsLink);
        reportsLink.click();
    }
    
    @Step("Get welcome message or user info")
    public String getUserInfo() {
        if (userDropdown.isVisible()) {
            return userDropdown.getText();
        }
        return "";
    }
}
