package org.example.openmrs.steps.ui;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.openmrs.flows.ui.UiLoginFlow;
import org.example.openmrs.flows.ui.CredentialValidity;
import org.example.openmrs.pages.HomePage;
import org.example.openmrs.pages.LoginPage;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginSteps {

    private final LoginPage loginPage;
    private final HomePage homePage;
    private final UiLoginFlow uiLoginFlow;

    public LoginSteps(
            LoginPage loginPage,
            HomePage homePage,
            UiLoginFlow uiLoginFlow
    ) {
        this.loginPage = loginPage;
        this.homePage = homePage;
        this.uiLoginFlow = uiLoginFlow;
    }

    @Given("I am on the OpenMRS login page")
    public void iAmOnTheOpenMrsLoginPage() {
        loginPage.open();
    }

    @When("I authenticate with valid credentials")
    public void iAuthenticateWithValidCredentials() {
        uiLoginFlow.login(CredentialValidity.VALID);
    }

    @When("I authenticate with invalid credentials")
    public void iAuthenticateWithInvalidCredentials() {
        uiLoginFlow.login(CredentialValidity.INVALID);
    }

    @Then("the home page should display the welcome message {string}")
    public void theHomePageShouldDisplayTheWelcomeMessage(String expectedMessage) {
        assertThat(homePage.getWelcomeMessage())
                .as("OpenMRS home page welcome message")
                .isEqualTo(expectedMessage);
    }
}
