package org.example.openmrs.pages.locators;

import org.example.openmrs.models.Gender;
import org.example.openmrs.models.PersonField;
import org.openqa.selenium.By;

public final class CreatePersonPageLocators {

    private CreatePersonPageLocators() {}

    public static By personNameInput() {
        return By.cssSelector("input#personName");
    }

    public static By birthdateInput() {
        return By.cssSelector("input#birthdate");
    }

    public static By datePicker() {
        return By.id("ui-datepicker-div");
    }

    public static By ageInput() {
        return By.cssSelector("input#age");
    }

    public static By genderInput(Gender gender) {
        return switch (gender) {
            case MALE -> By.cssSelector("input#gender-M");
            case FEMALE -> By.cssSelector("input#gender-F");
        };
    }

    public static By errorMessage(PersonField field) {
        return switch (field) {
            case NAME ->  By.cssSelector("span#nameError");
            case BIRTHDATE_OR_AGE ->  By.cssSelector("span#birthdateError");
            case GENDER ->  By.cssSelector("span#genderError");
        };
    }

    public static By createPersonButton() {
        return By.cssSelector("input[type='submit'][value='Create Person']");
    }
}
