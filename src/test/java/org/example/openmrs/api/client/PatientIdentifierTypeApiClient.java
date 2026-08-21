package org.example.openmrs.api.client;

import org.example.openmrs.config.ApiProperties;
import org.example.openmrs.models.IdentifierType;
import org.springframework.stereotype.Component;

@Component
public class PatientIdentifierTypeApiClient extends OpenMrsApiClient {

    private static final String PATH = "/ws/rest/v1/patientidentifiertype";

    public PatientIdentifierTypeApiClient(
            ApiProperties apiProperties
    ) {
        super(apiProperties);
    }

    public String getUuid(IdentifierType identifierType) {
        String uuid = request()
                .queryParam("v", "default")
                .queryParam("limit", 100)
                .when()
                .get(PATH)
                .then()
                .statusCode(200)
                .extract()
                .jsonPath()
                .getString("results.find { it.name == '%s' }.uuid"
                        .formatted(identifierType.label));

        if (uuid == null) {
            throw new IllegalStateException("Patient identifier type not found: %s"
                    .formatted(identifierType.label));
        }

        return uuid;
    }
}
