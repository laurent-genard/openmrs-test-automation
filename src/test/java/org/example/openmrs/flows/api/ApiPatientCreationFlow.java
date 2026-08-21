package org.example.openmrs.flows.api;

import io.restassured.response.Response;
import org.example.automation.models.JsonOverride;
import org.example.automation.utils.JsonUtil;
import org.example.openmrs.api.client.PatientApiClient;
import org.example.openmrs.api.dto.CreatePatientRequest;
import org.example.openmrs.api.dto.PatientIdentifierRequest;
import org.example.openmrs.api.dto.PersonNameRequest;
import org.example.openmrs.api.dto.PersonRequest;
import org.example.openmrs.models.Gender;
import org.example.openmrs.models.PatientData;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ObjectNode;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;

@Component
public class ApiPatientCreationFlow {

    private static final String CREATE_PATIENT_PAYLOAD =
            "testdata/payloads/api/patient/create-patient.json";

    private final PatientApiClient patientApiClient;
    private final JsonMapper jsonMapper;

    public ApiPatientCreationFlow(
            PatientApiClient patientApiClient,
            @Qualifier("jsonMapper") JsonMapper jsonMapper
    ) {
        this.patientApiClient = patientApiClient;
        this.jsonMapper = jsonMapper;
    }

    public Response createPatient(
            PatientData patient,
            String identifier,
            String identifierTypeUuid
    ) {
        return createPatient(
                patient,
                identifier,
                identifierTypeUuid,
                List.of());
    }

    public Response createPatient(
            PatientData patient,
            String identifier,
            String identifierTypeUuid,
            List<JsonOverride> overrides
    ) {
        ObjectNode payload = JsonUtil.load(jsonMapper, CREATE_PATIENT_PAYLOAD);

        payload = preparePayload(
                payload,
                identifier,
                identifierTypeUuid,
                patient);

        JsonUtil.applyOverrides(payload, overrides);

        return patientApiClient.createPatient(payload);
    }

    private ObjectNode preparePayload(
            ObjectNode payload,
            String identifier,
            String identifierTypeUuid,
            PatientData patient
    ) {
        CreatePatientRequest request = jsonMapper.treeToValue(payload, CreatePatientRequest.class);

        PatientIdentifierRequest identifierRequest = request.identifiers()
                .getFirst()
                .toBuilder()
                .identifier(identifier)
                .identifierType(identifierTypeUuid)
                .build();

        PersonNameRequest nameRequest = request.person()
                .names()
                .getFirst()
                .toBuilder()
                .givenName(patient.person().givenName())
                .middleName(patient.person().middleName())
                .familyName(patient.person().familyName())
                .build();

        PersonRequest personRequest = request.person()
                .toBuilder()
                .gender(genderValue(patient.person().gender()))
                .birthdate(toApiBirthdate(patient.person().birthdate()))
                .names(List.of(nameRequest))
                .build();

        CreatePatientRequest preparedRequest = request.toBuilder()
                .identifiers(List.of(identifierRequest))
                .person(personRequest)
                .build();

        return jsonMapper.valueToTree(preparedRequest);
    }

    private @Nullable String genderValue(@Nullable Gender gender) {
        return gender == null ? null : gender.value();
    }

    private @Nullable OffsetDateTime toApiBirthdate(
            @Nullable LocalDate birthdate
    ) {
        return birthdate == null
                ? null
                : birthdate.atStartOfDay().atOffset(ZoneOffset.UTC);
    }
}
