package org.example.openmrs.pages;

import org.example.automation.driver.WebDriverContext;
import org.example.automation.driver.WebDriverWaiter;
import org.example.automation.pages.BasePage;
import org.example.openmrs.pages.locators.SimilarPeoplePageLocators;
import org.springframework.stereotype.Component;

@Component
public class SimilarPeoplePage extends BasePage {

    protected SimilarPeoplePage(
            WebDriverContext webDriverContext,
            WebDriverWaiter waiter
    ) {
        super(webDriverContext, waiter);
    }

    public boolean isLoaded() {
        return isPresent(SimilarPeoplePageLocators.form());
    }

    public void continueWithNewPerson() {
        click(SimilarPeoplePageLocators.cannotFindPersonButton());
    }
}
