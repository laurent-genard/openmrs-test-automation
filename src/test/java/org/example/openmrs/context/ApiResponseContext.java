package org.example.openmrs.context;

import io.cucumber.spring.ScenarioScope;
import io.restassured.response.Response;
import lombok.Setter;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;

@Setter
@Component
@ScenarioScope
public class ApiResponseContext {

    private @Nullable Response response;

    public Response getResponse() {
        if (response == null) {
            throw new IllegalStateException(
                    "No API response is available in the current scenario");
        }

        return response;
    }
}
