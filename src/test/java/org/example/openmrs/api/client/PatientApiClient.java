package org.example.openmrs.api.client;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.example.openmrs.config.ApiProperties;
import org.springframework.stereotype.Component;
import tools.jackson.databind.node.ObjectNode;

@Component
public class PatientApiClient extends OpenMrsApiClient {

    private static final String CREATE_PATIENT_PATH =
            "/ws/rest/v1/patient";
    private static final String GET_PATIENT_PATH =
            "/ws/rest/v1/patient/{uuid}";
    private static final String UPDATE_PATIENT_IDENTIFIER_PATH =
            "/ws/rest/v1/patient/{patientUuid}/identifier/{identifierUuid}";

    public PatientApiClient(
            ApiProperties apiProperties
    ) {
        super(apiProperties);
    }

    public Response createPatient(ObjectNode payload) {
        return request()
                .contentType(ContentType.JSON)
                .body(payload.toString())
                .when()
                .post(CREATE_PATIENT_PATH);
    }

    public Response getPatient(String uuid) {
        return request()
                .pathParam("uuid", uuid)
                .queryParam("v", "full")
                .when()
                .get(GET_PATIENT_PATH);
    }

    public Response updatePatientIdentifier(
            String patientUuid,
            String identifierUuid,
            ObjectNode payload
    ) {
        return request()
                .contentType(ContentType.JSON)
                .pathParam("patientUuid", patientUuid)
                .pathParam("identifierUuid", identifierUuid)
                .body(payload.toString())
                .when()
                .post(UPDATE_PATIENT_IDENTIFIER_PATH);
    }
}
