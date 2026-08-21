package org.example.openmrs.api.client;

import org.example.openmrs.api.ApiSession;
import org.example.openmrs.config.ApiProperties;
import org.springframework.stereotype.Component;

@Component
public class IdentifierApiClient extends OpenMrsApiClient {

    private static final String GENERATE_IDENTIFIER_PATH = "/module/idgen/generateIdentifier.form";
    private static final int OPEN_MRS_ID_SOURCE = 1;
    private static final String NEW_PATIENT_COMMENT = "New Patient";

    private final ApiSession apiSession;

    public IdentifierApiClient(
            ApiProperties apiProperties,
            ApiSession apiSession
    ) {
        super(apiProperties);
        this.apiSession = apiSession;
    }

    public String generateOpenMrsId() {
        String sessionId = apiSession.getSessionId();

        return request()
                .cookie("JSESSIONID", sessionId)
                .queryParam("source", OPEN_MRS_ID_SOURCE)
                .queryParam("comment", NEW_PATIENT_COMMENT)
                .when()
                .get(GENERATE_IDENTIFIER_PATH)
                .then()
                .extract()
                .jsonPath()
                .getString("identifiers[0]");
    }
}
