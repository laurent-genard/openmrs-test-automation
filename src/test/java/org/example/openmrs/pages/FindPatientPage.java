package org.example.openmrs.pages;

import org.example.automation.driver.WebDriverContext;
import org.example.automation.driver.WebDriverWaiter;
import org.example.automation.pages.BasePage;
import org.example.openmrs.config.UiProperties;
import org.example.openmrs.pages.locators.FindPatientPageLocators;
import org.springframework.stereotype.Component;

import java.net.URI;

@Component
public class FindPatientPage extends BasePage {

    private static final URI PATH = URI.create("findPatient.htm");

    private final UiProperties uiProperties;

    protected FindPatientPage(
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

    public void searchPatient(String searchText) {
        type(FindPatientPageLocators.searchInput(), searchText);
    }

    public boolean isPatientDisplayed(String identifier) {
        return isDisplayed(FindPatientPageLocators.patientResult(identifier));
    }

    public String getNoSearchResultsMessage() {
        return findVisible(FindPatientPageLocators.searchResultMessageRow()).getText();
    }
}
