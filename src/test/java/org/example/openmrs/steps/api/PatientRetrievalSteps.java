package org.example.openmrs.steps.api;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.example.openmrs.api.client.PatientApiClient;
import org.example.openmrs.context.ApiResponseContext;
import org.example.openmrs.context.PatientContext;
import org.example.openmrs.models.PatientData;
import org.example.openmrs.models.PersonData;

import java.util.UUID;

import static org.hamcrest.Matchers.equalTo;

public class PatientRetrievalSteps {

    private final PatientContext patientContext;
    private final PatientApiClient patientApiClient;
    private final ApiResponseContext apiResponseContext;

    public PatientRetrievalSteps(
            PatientContext patientContext,
            PatientApiClient patientApiClient,
            ApiResponseContext apiResponseContext
    ) {
        this.patientContext = patientContext;
        this.patientApiClient = patientApiClient;
        this.apiResponseContext = apiResponseContext;
    }

    @When("I retrieve the patient")
    public void iRetrieveThePatient() {
        Response response = patientApiClient.getPatient(patientContext.getUuid());
        apiResponseContext.setResponse(response);
    }

    @When("I retrieve a patient with a non-existing UUID")
    public void iRetrieveAPatientWithANonExistingUUID() {
        String nonExistingUuid = UUID.randomUUID().toString();
        Response response = patientApiClient.getPatient(nonExistingUuid);
        apiResponseContext.setResponse(response);
    }

    @Then("the retrieved patient should contain the patient information")
    public void theRetrievedPatientShouldContainThePatientInformation() {
        PatientData patient = patientContext.getPatient();
        PersonData person = patient.person();

        apiResponseContext.getResponse()
                .then()
                .body("uuid", equalTo(patientContext.getUuid()))
                .body("person.gender", equalTo(person.gender() == null ? null : person.gender().value()))
                .body("person.preferredName.givenName", equalTo(person.givenName()))
                .body("person.preferredName.middleName", equalTo(person.middleName()))
                .body("person.preferredName.familyName", equalTo(person.familyName()));
    }
}
