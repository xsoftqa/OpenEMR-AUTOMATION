package com.openemr.pages;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;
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
        String baseUrl = System.getProperty("base.url", 
            "https://demo.openemr.io/openemr/interface/login/login.php?site=default");
        openUrl(baseUrl);
        waitForPageToLoad();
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
        // After successful login, we should be redirected away from login page
        // and the URL should contain 'main_screen' or similar
        waitFor(2).seconds();
        String currentUrl = getCurrentUrl();
        return !currentUrl.contains("login.php") && 
               (currentUrl.contains("main_screen") || currentUrl.contains("interface"));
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
