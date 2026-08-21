package org.example.openmrs.flows.ui;

import org.example.automation.driver.WebDriverWaiter;
import org.example.openmrs.models.PersonData;
import org.example.openmrs.pages.CreatePatientPage;
import org.example.openmrs.pages.CreatePersonPage;
import org.example.openmrs.pages.SimilarPeoplePage;
import org.openqa.selenium.TimeoutException;
import org.springframework.stereotype.Component;

@Component
public class UiPersonCreationFlow {

    private final CreatePersonPage createPersonPage;
    private final SimilarPeoplePage similarPeoplePage;
    private final CreatePatientPage createPatientPage;
    private final WebDriverWaiter waiter;

    public UiPersonCreationFlow(
            CreatePersonPage createPersonPage,
            SimilarPeoplePage similarPeoplePage,
            CreatePatientPage createPatientPage,
            WebDriverWaiter waiter
    ) {
        this.createPersonPage = createPersonPage;
        this.similarPeoplePage = similarPeoplePage;
        this.createPatientPage = createPatientPage;
        this.waiter = waiter;
    }

    public void createPerson(PersonData person) {
        createPersonPage.createPerson(person);
        PersonCreationResult result = waitForSuccessfulPersonCreation();
        if (result == PersonCreationResult.SIMILAR_PEOPLE) {
            similarPeoplePage.continueWithNewPerson();
        }
    }

    public void attemptToCreatePerson(PersonData person) {
        createPersonPage.createPerson(person);
    }

    private PersonCreationResult waitForSuccessfulPersonCreation() {
        try {
            return waiter.until(_ -> {
                if (similarPeoplePage.isLoaded()) {
                    return PersonCreationResult.SIMILAR_PEOPLE;
                }

                if (createPatientPage.isLoaded()) {
                    return PersonCreationResult.CREATE_PATIENT;
                }

                return null;
            });
        } catch (TimeoutException e) {
            throw new IllegalStateException(
                    "Person creation did not navigate to a supported page", e);
        }
    }
}
