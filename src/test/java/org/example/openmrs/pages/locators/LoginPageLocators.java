package org.example.openmrs.pages.locators;

import org.openqa.selenium.By;

public final class LoginPageLocators {

    private LoginPageLocators() {}

    public static By usernameInput() {
        return By.cssSelector("input#username");
    }

    public static By passwordInput() {
        return By.cssSelector("input#password");
    }

    public static By loginButton() {
        return By.cssSelector("input[type='submit'][value='Log In']");
    }
}
