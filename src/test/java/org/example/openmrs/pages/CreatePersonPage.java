package org.example.openmrs.pages;

import org.example.automation.driver.WebDriverContext;
import org.example.automation.driver.WebDriverWaiter;
import org.example.automation.pages.BasePage;
import org.example.openmrs.config.UiProperties;
import org.example.openmrs.models.PersonData;
import org.example.openmrs.models.PersonField;
import org.example.openmrs.pages.locators.CreatePersonPageLocators;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.time.format.DateTimeFormatter;

@Component
public class CreatePersonPage extends BasePage {

    private static final URI PATH = URI.create("findPatient.htm");
    private static final DateTimeFormatter BIRTHDATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final UiProperties uiProperties;

    protected CreatePersonPage(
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

    public void createPerson(PersonData person) {
        if (person.personName() != null) {
            type(CreatePersonPageLocators.personNameInput(), person.personName());
        }

        if (person.birthdate() != null) {
            type(CreatePersonPageLocators.birthdateInput(), person.birthdate().format(BIRTHDATE_FORMAT));
            closeDatePicker();
        }

        if (person.age() != null) {
            type(CreatePersonPageLocators.ageInput(), String.valueOf(person.age()));
        }

        if (person.gender() != null) {
            click(CreatePersonPageLocators.genderInput(person.gender()));
        }

        click(CreatePersonPageLocators.createPersonButton());
    }

    public String getErrorMessage(PersonField missingField) {
        return findVisible(CreatePersonPageLocators.errorMessage(missingField)).getText();
    }

    private void closeDatePicker() {
        executeJavaScript("""
            const datePicker = document.querySelector('#ui-datepicker-div');
            if (datePicker) {
                datePicker.style.display = 'none';
            }
            """);

        waitUntilInvisible(CreatePersonPageLocators.datePicker());
    }
}
