package com.openemr.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {
    
    @FindBy(id = "mainBox")
    private WebElementFacade mainBox;

    @FindBy(id = "mainMenu")
    private WebElementFacade mainMenu;

    @FindBy(css = "a[href*='logout']")
    private WebElementFacade logoutLink;

    @FindBy(id = "tabs_div")
    private WebElementFacade tabsDiv;
    
    public DashboardPage(WebDriver driver) {
        super(driver);
    }
    
    public DashboardPage() {
        super();
    }
    
    @Step("Check if dashboard is displayed")
    public boolean isDashboardDisplayed() {
        waitForPageToLoad();
        return mainBox.isVisible() && tabsDiv.isPresent();
    }
    
    @Step("Check if user is logged in")
    public boolean isUserLoggedIn() {
        return mainBox.isVisible() && !getCurrentUrl().contains("login");
    }
    
    @Step("Logout from application")
    public void logout() {
        waitForElementToBeClickable(logoutLink);
        logoutLink.click();
    }

    @Step("Navigate to Calendar")
    public void navigateToCalendar() {
        find(By.xpath("//div[contains(@class,'menuLabel') and normalize-space()='Calendar']")).click();
    }

    @Step("Navigate to Patient")
    public void navigateToPatient() {
        find(By.xpath("//div[contains(@class,'menuLabel') and normalize-space()='Patient']")).click();
    }

    @Step("Navigate to Reports")
    public void navigateToReports() {
        find(By.xpath("//div[contains(@class,'menuLabel') and normalize-space()='Reports']")).click();
    }
    
    @Step("Get welcome message or user info")
    public String getUserInfo() {
        return mainMenu.isVisible() ? mainMenu.getText() : "";
    }
}
