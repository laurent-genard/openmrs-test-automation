package org.example.openmrs.pages;

import org.example.automation.driver.WebDriverContext;
import org.example.automation.driver.WebDriverWaiter;
import org.example.automation.pages.BasePage;
import org.example.openmrs.models.Identifier;
import org.example.openmrs.models.IdentifierType;
import org.example.openmrs.models.PatientData;
import org.example.openmrs.pages.locators.CreatePatientPageLocators;
import org.springframework.stereotype.Component;

@Component
public class CreatePatientPage extends BasePage {

    protected CreatePatientPage(
            WebDriverContext webDriverContext,
            WebDriverWaiter waiter
    ) {
        super(webDriverContext, waiter);
    }

    public boolean isLoaded() {
        return isPresent(CreatePatientPageLocators.form());
    }

    public void createPatient(PatientData patient) {
        for (Identifier id : patient.identifiers()) {
            IdentifierType idType = id.identifierType();
            if (idType != null) {
                selectByVisibleText(
                        CreatePatientPageLocators.newIdentifierTypeSelect(),
                        idType.label);
                if (id.generate() != null) {
                    setChecked(
                            CreatePatientPageLocators.lastGenerateCheckboxInput(idType),
                            id.generate());
                    waitUntilValueIsNotBlank(
                            CreatePatientPageLocators.lastIdentifierInput(idType));
                }
            }
        }

        click(CreatePatientPageLocators.saveButton());
    }
}
