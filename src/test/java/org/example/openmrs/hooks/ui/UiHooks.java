package org.example.openmrs.hooks.ui;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.example.automation.driver.WebDriverContext;
import org.example.openmrs.flows.ui.UiLoginFlow;
import org.example.openmrs.flows.ui.CredentialValidity;

public class UiHooks {

    private final WebDriverContext webDriverContext;
    private final UiLoginFlow uiLoginFlow;

    public UiHooks(
            WebDriverContext webDriverContext,
            UiLoginFlow uiLoginFlow)
    {
        this.webDriverContext = webDriverContext;
        this.uiLoginFlow = uiLoginFlow;
    }

    @Before(order = 0)
    public void setupBrowser() {
        webDriverContext.getDriver();
    }

    @Before(value = "@requiresUiLogin", order = 1)
    public void login() {
        uiLoginFlow.login(CredentialValidity.VALID);
    }

    @After(order = 0)
    public void teardownBrowser() {
        webDriverContext.quitDriver();
    }
}
