package org.example.openmrs.pages.locators;

import org.openqa.selenium.By;

public final class FindPatientPageLocators {

    private FindPatientPageLocators() {}

    public static By searchInput() {
        return By.cssSelector("input#inputNode");
    }

    public static By patientResult(String identifier) {
        return By.xpath(
                "//table[@id='openmrsSearchTable']/tbody/tr[td[1][normalize-space()='%s']]"
                        .formatted(identifier));
    }

    public static By searchResultMessageRow() {
        return By.cssSelector("#openmrsSearchTable tbody tr:has(td[colspan])");
    }
}
