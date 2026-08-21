package org.example.openmrs.pages.locators;

import org.example.openmrs.models.IdentifierType;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;

public final class CreatePatientPageLocators {

    private CreatePatientPageLocators() {}

    public static By form() {
        return By.id("patientModel");
    }

    public static By newIdentifierTypeSelect() {
        return By.cssSelector("select#newIdentifierTypeSelector");
    }

    public static By lastIdentifierRow(IdentifierType identifierType) {
        return By.xpath("(//span[@class='identifierTypeName' and normalize-space()='%s'])[last()]/ancestor::tr[1]"
                .formatted(identifierType.label));
    }

    public static By lastGenerateCheckboxInput(IdentifierType identifierType) {
        By generateCheckbox = By.cssSelector("input.autoGenerationOption");
        return new ByChained(lastIdentifierRow(identifierType), generateCheckbox);
    }

    public static By lastIdentifierInput(IdentifierType identifierType) {
        By identifierInput = By.cssSelector("input[name$='.identifier']");
        return new ByChained(lastIdentifierRow(identifierType), identifierInput);
    }

    public static By saveButton() {
        return By.cssSelector("input#addButton");
    }
}
