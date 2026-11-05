package com.openemr.steps;

import com.openemr.pages.DashboardPage;
import com.openemr.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.core.Serenity;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginSteps {
    
    @Steps
    private LoginPage loginPage;
    
    @Steps
    private DashboardPage dashboardPage;
    
    @Given("the user is on the OpenEMR login page")
    public void theUserIsOnTheOpenEMRLoginPage() {
        loginPage.navigateToLoginPage();
        assertThat(loginPage.isLoginPageDisplayed())
            .as("Login page should be displayed")
            .isTrue();
    }
    
    @When("the user enters username {string}")
    public void theUserEntersUsername(String username) {
        loginPage.enterUsername(username);
    }
    
    @When("the user enters password {string}")
    public void theUserEntersPassword(String password) {
        loginPage.enterPassword(password);
    }
    
    @When("the user clicks the login button")
    public void theUserClicksTheLoginButton() {
        loginPage.clickLoginButton();
    }
    
    @Given("the user logs in with username {string} and password {string}")
    public void theUserLogsInWithUsernameAndPassword(String username, String password) {
        loginPage.loginWith(username, password);
    }
    
    @When("the user logs in with valid credentials")
    public void theUserLogsInWithValidCredentials() {
        String username = System.getProperty("test.username", "admin");
        String password = System.getProperty("test.password", "pass");
        loginPage.loginWith(username, password);
    }
    
    @When("the user logs in with invalid credentials")
    public void theUserLogsInWithInvalidCredentials() {
        loginPage.loginWith("invalid_user", "invalid_pass");
    }
    
   @Then("the user should be successfully logged in")
    public void theUserShouldBeSuccessfullyLoggedIn() {
        assertThat(loginPage.isLoginSuccessful())
            .as("User should be successfully logged in")
            .isTrue();
        
        assertThat(dashboardPage.isUserLoggedIn())
            .as("Dashboard should be accessible")
            .isTrue();
    }
    
    @Then("the user should see the dashboard")
    public void theUserShouldSeeTheDashboard() {
        assertThat(dashboardPage.isDashboardDisplayed())
            .as("Dashboard should be displayed")
            .isTrue();
    }
    
    @Then("the user should see an error message")
    public void theUserShouldSeeAnErrorMessage() {
        assertThat(loginPage.isErrorMessageDisplayed())
            .as("Error message should be displayed")
            .isTrue();
    }
    
    @Then("the user should remain on the login page")
    public void theUserShouldRemainOnTheLoginPage() {
        assertThat(loginPage.isLoginPageDisplayed())
            .as("User should remain on login page")
            .isTrue();
    }
    
    @Then("the login should be unsuccessful")
    public void theLoginShouldBeUnsuccessful() {
        assertThat(loginPage.isLoginSuccessful())
            .as("Login should be unsuccessful")
            .isFalse();
    }
    
    @When("the user clears the login form")
    public void theUserClearsTheLoginForm() {
        loginPage.clearLoginForm();
    }
    
    @Then("the current URL should contain {string}")
    public void theCurrentURLShouldContain(String urlFragment) {
        String currentUrl = loginPage.getCurrentPageUrl();
        assertThat(currentUrl)
            .as("Current URL should contain: " + urlFragment)
            .contains(urlFragment);
    }
    
    @Given("the user navigates to OpenEMR application")
    public void theUserNavigatesToOpenEMRApplication() {
        loginPage.navigateToLoginPage();
    }
    
    @Then("the login should be successful")
    public void theLoginShouldBeSuccessful() {
        assertThat(loginPage.isLoginSuccessful())
            .as("Login should be successful")
            .isTrue();
    }
}
