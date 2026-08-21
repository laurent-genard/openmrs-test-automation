package org.example.openmrs.api.client;

import io.restassured.specification.RequestSpecification;
import org.example.automation.api.RestAssuredClient;
import org.example.openmrs.config.ApiProperties;

public class OpenMrsApiClient extends RestAssuredClient {

    private final ApiProperties apiProperties;

    protected OpenMrsApiClient(ApiProperties apiProperties) {
        this.apiProperties = apiProperties;
    }

    protected RequestSpecification request() {
        return request(
                apiProperties.baseUrl(),
                apiProperties.username(),
                apiProperties.password());
    }
}
