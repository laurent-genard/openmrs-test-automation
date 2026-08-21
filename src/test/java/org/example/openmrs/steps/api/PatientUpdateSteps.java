package org.example.openmrs.steps.api;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.example.openmrs.api.client.IdentifierApiClient;
import org.example.openmrs.context.ApiResponseContext;
import org.example.openmrs.context.PatientContext;
import org.example.openmrs.flows.api.ApiPatientUpdateFlow;

import java.util.UUID;

import static org.hamcrest.Matchers.hasItem;

public class PatientUpdateSteps {

    private final PatientContext patientContext;
    private final IdentifierApiClient identifierApiClient;
    private final ApiPatientUpdateFlow apiPatientUpdateFlow;
    private final ApiResponseContext apiResponseContext;

    public PatientUpdateSteps(
            PatientContext patientContext,
            IdentifierApiClient identifierApiClient,
            ApiPatientUpdateFlow apiPatientUpdateFlow,
            ApiResponseContext apiResponseContext
    ) {
        this.patientContext = patientContext;
        this.identifierApiClient = identifierApiClient;
        this.apiPatientUpdateFlow = apiPatientUpdateFlow;
        this.apiResponseContext = apiResponseContext;
    }

    @When("I update the patient's identifier( through the API)")
    public void iUpdateThePatientIdentifier() {
        String patientUuid = patientContext.getUuid();
        String patientIdentifierUuid = patientContext.getIdentifierUuid();
        String newPatientIdentifier = identifierApiClient.generateOpenMrsId();

        patientContext.setIdentifier(newPatientIdentifier);

        Response response = apiPatientUpdateFlow.updatePatientIdentifier(
                patientUuid,
                patientIdentifierUuid,
                newPatientIdentifier);

        apiResponseContext.setResponse(response);
    }

    @When("I update its identifier for a non-existing patient")
    public void iUpdateItsIdentifierForANonExistingPatient() {
        String nonExistingPatientUuid = UUID.randomUUID().toString();
        String patientIdentifierUuid = patientContext.getIdentifierUuid();
        String newPatientIdentifier = identifierApiClient.generateOpenMrsId();

        Response response = apiPatientUpdateFlow.updatePatientIdentifier(
                nonExistingPatientUuid,
                patientIdentifierUuid,
                newPatientIdentifier);

        apiResponseContext.setResponse(response);
    }

    @When("I update a non-existing identifier for the patient")
    public void iUpdateANonExistingIdentifierForThePatient() {
        String patientUuid = patientContext.getUuid();
        String nonExistingIdentifierUuid = UUID.randomUUID().toString();
        String newPatientIdentifier = identifierApiClient.generateOpenMrsId();

        Response response = apiPatientUpdateFlow.updatePatientIdentifier(
                patientUuid,
                nonExistingIdentifierUuid,
                newPatientIdentifier
        );

        apiResponseContext.setResponse(response);
    }

    @Then("the retrieved patient should have the updated identifier")
    public void theRetrievedPatientShouldHaveTheUpdatedIdentifier() {
        apiResponseContext.getResponse()
                .then()
                .body(
                        "identifiers.identifier",
                        hasItem(patientContext.getIdentifier()));
    }
}
