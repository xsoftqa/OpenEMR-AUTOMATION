package com.openemr.steps;

import com.openemr.pages.DashboardPage;
import com.openemr.pages.LoginPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

import static org.assertj.core.api.Assertions.assertThat;

public class DashboardSteps {
    
    @Steps
    private DashboardPage dashboardPage;
    
    @Steps
    private LoginPage loginPage;
    
    @When("the user navigates to Calendar")
    public void theUserNavigatesToCalendar() {
        dashboardPage.navigateToCalendar();
    }
    
    @When("the user navigates to Patient")
    public void theUserNavigatesToPatient() {
        dashboardPage.navigateToPatient();
    }
    
    @When("the user navigates to Reports")
    public void theUserNavigatesToReports() {
        dashboardPage.navigateToReports();
    }
    
    @When("the user logs out from the application")
    public void theUserLogsOutFromTheApplication() {
        dashboardPage.logout();
    }
    
    @Then("the user should be redirected to login page")
    public void theUserShouldBeRedirectedToLoginPage() {
        assertThat(loginPage.isLoginPageDisplayed())
            .as("User should be redirected to login page")
            .isTrue();
        
        String currentUrl = loginPage.getCurrentPageUrl();
        assertThat(currentUrl)
            .as("URL should contain login.php")
            .contains("login.php");
    }
}
