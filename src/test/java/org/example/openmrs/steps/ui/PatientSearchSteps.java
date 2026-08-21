package org.example.openmrs.steps.ui;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.openmrs.context.PatientContext;
import org.example.openmrs.pages.FindPatientPage;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

public class PatientSearchSteps {

    private final PatientContext patientContext;
    private final FindPatientPage findPatientPage;

    public PatientSearchSteps(
            PatientContext patientContext,
            FindPatientPage findPatientPage
    ) {
        this.patientContext = patientContext;
        this.findPatientPage = findPatientPage;
    }

    @Given("I am on the patient search page")
    public void iAmOnThePatientSearchPage() {
        findPatientPage.open();
    }

    @When("I search for the patient( in the application)")
    public void iSearchForThePatient() {
        String identifier = patientContext.getIdentifier();
        findPatientPage.searchPatient(identifier);
    }

    @When("I search for a non-existing patient")
    public void iSearchForANonExistingPatient() {
        String nonExistingPatient = "non-existing-" + UUID.randomUUID();
        findPatientPage.searchPatient(nonExistingPatient);
    }

    @Then("the patient should be displayed in the search results")
    public void thePatientShouldBeDisplayedInTheSearchResults() {
        String identifier = patientContext.getIdentifier();

        assertThat(findPatientPage.isPatientDisplayed(identifier))
                .as("Patient with identifier '%s' should be displayed in the search results", identifier)
                .isTrue();
    }

    @Then("the search results should display the message {string}")
    public void theSearchResultsShouldDisplayTheMessage(String expectedMessage) {
        assertThat(findPatientPage.getNoSearchResultsMessage())
                .isEqualTo(expectedMessage);
    }

    @Then("the updated identifier should be displayed in the search results")
    public void theUpdatedIdentifierShouldBeDisplayedInTheSearchResults() {
        String identifier = patientContext.getIdentifier();
        assertThat(findPatientPage.isPatientDisplayed(identifier))
                .as("Patient with updated identifier '%s' should be displayed in the search results", identifier)
                .isTrue();
    }
}
