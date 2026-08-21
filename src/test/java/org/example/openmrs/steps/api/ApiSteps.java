package org.example.openmrs.steps.api;

import io.cucumber.java.en.Then;
import org.example.openmrs.context.ApiResponseContext;

public class ApiSteps {

    private final ApiResponseContext apiResponseContext;

    public ApiSteps(
            ApiResponseContext apiResponseContext
    ) {
        this.apiResponseContext = apiResponseContext;
    }

    @Then("the response status should be {int}")
    public void theResponseStatusShouldBe(int expectedStatus) {
        apiResponseContext.getResponse()
                .then()
                .statusCode(expectedStatus);
    }
}
