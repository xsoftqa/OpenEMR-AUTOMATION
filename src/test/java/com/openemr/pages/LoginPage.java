package com.openemr.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;
import com.openemr.utils.ConfigManager;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    @FindBy(id = "authUser")
    private WebElementFacade usernameField;
    
    @FindBy(id = "clearPass")
    private WebElementFacade passwordField;
    
    @FindBy(id = "login-button")
    private WebElementFacade loginButton;
    
    @FindBy(css = ".alert.alert-danger")
    private WebElementFacade errorMessage;
    
    @FindBy(css = ".navbar-brand")
    private WebElementFacade openEmrLogo;
    
    @FindBy(id = "language_form_sel")
    private WebElementFacade languageDropdown;
    
    @FindBy(css = ".form-group label[for='authUser']")
    private WebElementFacade usernameLabel;
    
    @FindBy(css = ".form-group label[for='clearPass']")
    private WebElementFacade passwordLabel;
    
    public LoginPage(WebDriver driver) {
        super(driver);
    }
    
    public LoginPage() {
        super();
    }


    
    @Step("Navigate to OpenEMR login page")
    public void navigateToLoginPage() {
        // reads directly from serenity.properties
        // (and allows system property overrides at runtime since ConfigManager merges both)
        // The flow is now: serenity.properties → ConfigManager → LoginPage,
        // with no hardcoded fallback URL needed in the step code.
        String baseUrl = ConfigManager.getInstance().getBaseUrl();
        openUrl(baseUrl);
        waitForElementToBeVisible(usernameField);
    }
    
    @Step("Enter username: {0}")
    public void enterUsername(String username) {
        waitForElementToBeVisible(usernameField);
        usernameField.clear();
        usernameField.sendKeys(username);
    }
    
    @Step("Enter password")
    public void enterPassword(String password) {
        waitForElementToBeVisible(passwordField);
        passwordField.clear();
        passwordField.sendKeys(password);
    }
    
    @Step("Click login button")
    public void clickLoginButton() {
        waitForElementToBeClickable(loginButton);
        loginButton.click();
    }
    
    @Step("Login with credentials: {0}")
    public void loginWith(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }
    
    @Step("Check if login page is displayed")
    public boolean isLoginPageDisplayed() {
        waitForPageToLoad();
        return usernameField.isVisible() && passwordField.isVisible() && loginButton.isVisible();
    }
    
    @Step("Check if error message is displayed")
    public boolean isErrorMessageDisplayed() {
        return errorMessage.isVisible();
    }
    
    @Step("Get error message text")
    public String getErrorMessage() {
        if (isErrorMessageDisplayed()) {
            return errorMessage.getText();
        }
        return "";
    }
    
    @Step("Check if login was successful")
    public boolean isLoginSuccessful() {
        try {
            waitForCondition().until(driver -> !driver.getCurrentUrl().contains("login"));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    @Step("Get current page URL")
    public String getCurrentPageUrl() {
        return getCurrentUrl();
    }
    
    @Step("Clear login form")
    public void clearLoginForm() {
        if (usernameField.isVisible()) {
            usernameField.clear();
        }
        if (passwordField.isVisible()) {
            passwordField.clear();
        }
    }
}
