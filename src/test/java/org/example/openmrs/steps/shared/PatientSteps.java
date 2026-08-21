package org.example.openmrs.steps.shared;

import io.cucumber.java.en.Given;
import io.restassured.response.Response;
import org.example.openmrs.api.client.IdentifierApiClient;
import org.example.openmrs.api.client.PatientIdentifierTypeApiClient;
import org.example.openmrs.context.PatientContext;
import org.example.openmrs.flows.api.ApiPatientCreationFlow;
import org.example.openmrs.models.IdentifierType;
import org.example.openmrs.models.PatientData;
import org.example.openmrs.testdata.PatientDataFactory;

public class PatientSteps {

    private final IdentifierApiClient identifierApiClient;
    private final PatientIdentifierTypeApiClient patientIdentifierTypeApiClient;
    private final ApiPatientCreationFlow apiPatientCreationFlow;
    private final PatientContext patientContext;

    public PatientSteps(
            IdentifierApiClient identifierApiClient,
            PatientIdentifierTypeApiClient patientIdentifierTypeApiClient,
            ApiPatientCreationFlow apiPatientCreationFlow,
            PatientContext patientContext
    ) {
        this.identifierApiClient = identifierApiClient;
        this.patientIdentifierTypeApiClient = patientIdentifierTypeApiClient;
        this.apiPatientCreationFlow = apiPatientCreationFlow;
        this.patientContext = patientContext;
    }

    @Given("a patient has been registered( through the API)")
    public void aPatientHasBeenRegistered() {
        PatientData patient = PatientDataFactory.validPatient();
        String openMrsId = identifierApiClient.generateOpenMrsId();
        String openMrsIdUuid = patientIdentifierTypeApiClient.getUuid(IdentifierType.OPEN_MRS_ID);

        Response response = apiPatientCreationFlow.createPatient(patient, openMrsId, openMrsIdUuid);

        response.then().statusCode(201);

        patientContext.setPatient(patient);
        patientContext.setUuid(response.jsonPath().getString("uuid"));
        patientContext.setIdentifier(openMrsId);
        patientContext.setIdentifierUuid(response.jsonPath().getString("identifiers[0].uuid"));
        patientContext.setIdentifierTypeUuid(openMrsIdUuid);
    }
}
