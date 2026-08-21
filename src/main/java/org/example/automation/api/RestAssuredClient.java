package org.example.automation.api;

import io.restassured.config.LogConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.net.URI;

import static io.restassured.RestAssured.given;

public class RestAssuredClient {

    private static final RestAssuredConfig CONFIG =
            RestAssuredConfig
                    .config()
                    .logConfig(
                            LogConfig
                                    .logConfig()
                                    .enableLoggingOfRequestAndResponseIfValidationFails());

    protected RequestSpecification request(
            URI baseUri,
            String username,
            String password
    ) {
        return given()
                .config(CONFIG)
                .baseUri(baseUri.toString())
                .auth()
                .preemptive()
                .basic(username, password)
                .accept(ContentType.JSON);
    }
}
