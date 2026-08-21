package org.example.openmrs.pages.locators;

import org.openqa.selenium.By;

public final class SimilarPeoplePageLocators {

    private SimilarPeoplePageLocators() {}

    public static By form() {
        return By.id("addPersonForm");
    }

    public static By cannotFindPersonButton() {
        return By.cssSelector("input[type='submit'][value='I cannot find the person on the list']");
    }
}
