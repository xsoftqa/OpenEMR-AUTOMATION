package com.openemr.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BasePage extends PageObject {
    
    protected WebDriverWait wait;
    
    public BasePage(WebDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }
    
    public BasePage() {
        super();
    }
    
    public void waitForPageToLoad() {
        waitFor(3).seconds();
        // waitForTitleToContain("OpenEMR");
    }
    
    public void waitForElementToBeVisible(WebElementFacade element) {
        waitFor(element).waitUntilVisible();
    }
    
    public void waitForElementToBeClickable(WebElementFacade element) {
        waitFor(element).waitUntilClickable();
    }
    
    public String getCurrentUrl() {
        return getDriver().getCurrentUrl();
    }
    
    public String getPageTitle() {
        return getDriver().getTitle();
    }
}
