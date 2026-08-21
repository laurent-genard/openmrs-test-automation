package org.example.openmrs.steps.ui;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.openmrs.context.PatientContext;
import org.example.openmrs.flows.ui.UiPatientRegistrationFlow;
import org.example.openmrs.flows.ui.UiPersonCreationFlow;
import org.example.openmrs.models.PatientData;
import org.example.openmrs.models.PersonData;
import org.example.openmrs.models.PersonField;
import org.example.openmrs.pages.CreatePersonPage;
import org.example.openmrs.pages.PatientDashboardPage;
import org.example.openmrs.testdata.PatientDataFactory;

import static org.assertj.core.api.Assertions.assertThat;

public class PatientRegistrationSteps {

    private final PatientContext patientContext;
    private final CreatePersonPage createPersonPage;
    private final PatientDashboardPage patientDashboardPage;
    private final UiPatientRegistrationFlow uiPatientRegistrationFlow;
    private final UiPersonCreationFlow uiPersonCreationFlow;

    public PatientRegistrationSteps(
            PatientContext patientContext,
            CreatePersonPage createPersonPage,
            PatientDashboardPage patientDashboardPage,
            UiPatientRegistrationFlow uiPatientRegistrationFlow,
            UiPersonCreationFlow uiPersonCreationFlow
    ) {
        this.patientContext = patientContext;
        this.createPersonPage = createPersonPage;
        this.patientDashboardPage = patientDashboardPage;
        this.uiPatientRegistrationFlow = uiPatientRegistrationFlow;
        this.uiPersonCreationFlow = uiPersonCreationFlow;
    }

    @Given("I am on the patient registration page")
    public void iAmOnThePatientRegistrationPage() {
        createPersonPage.open();
    }

    @When("I register a patient with valid information")
    public void iRegisterAPatientWithValidInformation() {
        PatientData patient = PatientDataFactory
                .validPatient();

        patientContext.setPatient(patient);
        uiPatientRegistrationFlow.registerPatient(patient);
    }

    @When("I attempt to create a person without {personField}")
    public void iAttemptToRegisterAPatientWithoutAMissingInformation(PersonField missingField) {
        PersonData person = PatientDataFactory
                .validPatient()
                .person()
                .without(missingField);

        uiPersonCreationFlow.attemptToCreatePerson(person);
    }

    @Then("the {personField} error message should display {string}")
    public void theMissingFieldErrorMessageShouldDisplay(PersonField missingField, String expectedMessage) {
        String actualMessage = createPersonPage.getErrorMessage(missingField);
        assertThat(actualMessage)
                .as("Error message should display the expected message")
                .isEqualTo(expectedMessage);
    }

    @Then("the registered patient's dashboard should be displayed")
    public void theRegisteredPatientSDashboardShouldBeDisplayed() {
        PatientData patient = patientContext.getPatient();
        assertThat(patientDashboardPage.patientName())
                .as("Patient dashboard should display the registered patient")
                .isEqualTo(patient.person().personName());
    }
}
