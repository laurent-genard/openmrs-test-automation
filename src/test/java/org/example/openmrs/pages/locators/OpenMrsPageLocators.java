package org.example.openmrs.pages.locators;

import org.openqa.selenium.By;

public class OpenMrsPageLocators {

    public static By errorMessage() {
        return By.cssSelector("#openmrs_error");
    }
}
