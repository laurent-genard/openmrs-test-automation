package org.example.openmrs.flows.ui;

import org.example.openmrs.config.UiProperties;
import org.example.openmrs.pages.LoginPage;
import org.springframework.stereotype.Component;

@Component
public class UiLoginFlow {

    private static final String INVALID_USERNAME = "invalid-user";
    private static final String INVALID_PASSWORD = "invalid-password";

    private final LoginPage loginPage;
    private final UiProperties uiProperties;

    public UiLoginFlow(
            LoginPage loginPage,
            UiProperties uiProperties
    ) {
        this.loginPage = loginPage;
        this.uiProperties = uiProperties;
    }

    public void loginFromLoginPage(CredentialValidity validity) {
        loginPage.open();
        login(validity);
    }

    public void login(CredentialValidity validity) {
        switch (validity) {
            case VALID -> loginPage.login(
                    uiProperties.username(),
                    uiProperties.password());
            case INVALID -> loginPage.login(
                    INVALID_USERNAME,
                    INVALID_PASSWORD);
        }
    }
}
