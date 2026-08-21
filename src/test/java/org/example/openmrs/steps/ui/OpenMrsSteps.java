package org.example.openmrs.steps.ui;

import io.cucumber.java.en.Then;
import org.example.openmrs.pages.OpenMrsPage;

import static org.assertj.core.api.Assertions.assertThat;

public class OpenMrsSteps {

    private final OpenMrsPage openMrsPage;

    public OpenMrsSteps(
            OpenMrsPage openMrsPage
    ) {
        this.openMrsPage = openMrsPage;
    }

    @Then("the message {string} should be displayed")
    public void theMessageShouldBeDisplayed(String expectedMessage) {
        assertThat(openMrsPage.getMessage())
                .as("Displayed message")
                .isEqualTo(expectedMessage);
    }

    @Then("the error message {string} should be displayed")
    public void theErrorMessageShouldBeDisplayed(String expectedMessage) {
        assertThat(openMrsPage.getErrorMessage())
                .as("Displayed error message")
                .isEqualTo(expectedMessage);
    }
}
