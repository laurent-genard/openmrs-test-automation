package org.example.openmrs.pages;

import org.example.automation.driver.WebDriverContext;
import org.example.automation.driver.WebDriverWaiter;
import org.example.automation.pages.BasePage;
import org.example.openmrs.config.UiProperties;
import org.example.openmrs.pages.locators.LoginPageLocators;
import org.springframework.stereotype.Component;

import java.net.URI;

@Component
public class LoginPage extends BasePage {

    private static final URI PATH = URI.create("login.htm");

    private final UiProperties uiProperties;

    protected LoginPage(
            WebDriverContext webDriverContext,
            WebDriverWaiter waiter,
            UiProperties uiProperties
    ) {
        super(webDriverContext, waiter);
        this.uiProperties = uiProperties;
    }

    public void open() {
        navigateTo(uiProperties.baseUrl().resolve(PATH));
    }

    public void login(String username, String password) {
        type(LoginPageLocators.usernameInput(), username);
        type(LoginPageLocators.passwordInput(), password);
        click(LoginPageLocators.loginButton());
    }
}
