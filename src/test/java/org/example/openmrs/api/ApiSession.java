package org.example.openmrs.api;

import io.cucumber.spring.ScenarioScope;
import io.restassured.response.Response;
import org.example.openmrs.api.client.OpenMrsApiClient;
import org.example.openmrs.config.ApiProperties;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;

@Component
@ScenarioScope
public class ApiSession extends OpenMrsApiClient {

    private static final String SESSION_PATH = "/ws/rest/v1/session";

    private @Nullable String sessionId;

    public ApiSession(
            ApiProperties apiProperties
    ) {
        super(apiProperties);
    }

    public String getSessionId() {
        if (sessionId == null) {
            sessionId = createSession();
        }
        return sessionId;
    }

    private String createSession() {
        Response response = request()
                .when()
                .get(SESSION_PATH);

        response.then()
                .statusCode(200);

        String createdSessionId = response.getCookie("JSESSIONID");

        if (createdSessionId == null || createdSessionId.isBlank()) {
            throw new IllegalStateException(
                    "OpenMRS authentication did not return a JSESSIONID");
        }

        return createdSessionId;
    }
}
