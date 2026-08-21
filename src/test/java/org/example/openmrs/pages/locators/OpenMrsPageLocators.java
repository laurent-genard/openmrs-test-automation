package org.example.openmrs.pages.locators;

import org.openqa.selenium.By;

public final class OpenMrsPageLocators {

    private OpenMrsPageLocators() {}

    public static By message() {
        return By.cssSelector("#openmrs_msg");
    }

    public static By errorMessage() {
        return By.cssSelector("#openmrs_error");
    }
}
