package org.example.openmrs.flows.api;

import io.restassured.response.Response;
import org.example.automation.utils.JsonUtil;
import org.example.openmrs.api.client.PatientApiClient;
import org.example.openmrs.api.dto.UpdatePatientIdentifierRequest;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ObjectNode;

@Component
public class ApiPatientUpdateFlow {

    private static final String UPDATE_PATIENT_IDENTIFIER_PAYLOAD =
            "testdata/payloads/api/patient/update-patient-identifier.json";

    private final PatientApiClient patientApiClient;
    private final JsonMapper jsonMapper;

    public ApiPatientUpdateFlow(
            PatientApiClient patientApiClient,
            @Qualifier("jsonMapper") JsonMapper jsonMapper
    ) {
        this.patientApiClient = patientApiClient;
        this.jsonMapper = jsonMapper;
    }

    public Response updatePatientIdentifier(
            String patientUuid,
            String identifierUuid,
            String identifier
    ) {
        ObjectNode payload = JsonUtil.load(jsonMapper, UPDATE_PATIENT_IDENTIFIER_PAYLOAD);

        payload = preparePayload(payload, identifier);

        return patientApiClient.updatePatientIdentifier(
                patientUuid,
                identifierUuid,
                payload);
    }

    private ObjectNode preparePayload(
            ObjectNode payload,
            String identifier
    ) {
        UpdatePatientIdentifierRequest request = jsonMapper.treeToValue(payload, UpdatePatientIdentifierRequest.class);

        UpdatePatientIdentifierRequest preparedRequest = request.toBuilder()
                .identifier(identifier)
                .build();

        return jsonMapper.valueToTree(preparedRequest);
    }
}
