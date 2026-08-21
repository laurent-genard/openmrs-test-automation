package org.example.openmrs.pages.locators;

import org.openqa.selenium.By;

public final class PatientDashboardPageLocators {

    private PatientDashboardPageLocators() {}

    public static By patientName() {
        return By.id("patientHeaderPatientName");
    }
}
