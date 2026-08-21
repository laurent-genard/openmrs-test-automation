package org.example.openmrs.steps.api;

import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.example.automation.models.JsonOverride;
import org.example.openmrs.api.client.IdentifierApiClient;
import org.example.openmrs.api.client.PatientIdentifierTypeApiClient;
import org.example.openmrs.context.ApiResponseContext;
import org.example.openmrs.context.PatientContext;
import org.example.openmrs.flows.api.ApiPatientCreationFlow;
import org.example.openmrs.models.IdentifierType;
import org.example.openmrs.models.PatientData;
import org.example.openmrs.testdata.PatientDataFactory;

import java.util.List;

public class PatientCreationSteps {

    private final IdentifierApiClient identifierApiClient;
    private final PatientIdentifierTypeApiClient patientIdentifierTypeApiClient;
    private final PatientContext patientContext;
    private final ApiPatientCreationFlow apiPatientCreationFlow;
    private final ApiResponseContext apiResponseContext;

    public PatientCreationSteps(
            IdentifierApiClient identifierApiClient,
            PatientIdentifierTypeApiClient patientIdentifierTypeApiClient,
            PatientContext patientContext,
            ApiPatientCreationFlow apiPatientCreationFlow,
            ApiResponseContext apiResponseContext
    ) {
        this.identifierApiClient = identifierApiClient;
        this.patientIdentifierTypeApiClient = patientIdentifierTypeApiClient;
        this.patientContext = patientContext;
        this.apiPatientCreationFlow = apiPatientCreationFlow;
        this.apiResponseContext = apiResponseContext;
    }

    @When("I send a patient creation request")
    public void iSendAPatientCreationRequest() {
        preparePatientCreation();

        Response response = apiPatientCreationFlow.createPatient(
                patientContext.getPatient(),
                patientContext.getIdentifier(),
                patientContext.getIdentifierTypeUuid());

        apiResponseContext.setResponse(response);
    }

    @When("I send a patient creation request with the following fields overridden:")
    public void iSendAPatientCreationRequestWithTheFollowingFieldsOverridden(List<JsonOverride> overrides) {
        preparePatientCreation();

        Response response = apiPatientCreationFlow.createPatient(
                patientContext.getPatient(),
                patientContext.getIdentifier(),
                patientContext.getIdentifierTypeUuid(),
                overrides);

        apiResponseContext.setResponse(response);
    }

    private void preparePatientCreation() {
        PatientData patient = PatientDataFactory.validPatient();
        String identifier = identifierApiClient.generateOpenMrsId();
        String identifierTypeUuid = patientIdentifierTypeApiClient.getUuid(IdentifierType.OPEN_MRS_ID);

        patientContext.setPatient(patient);
        patientContext.setIdentifier(identifier);
        patientContext.setIdentifierTypeUuid(identifierTypeUuid);
    }
}
