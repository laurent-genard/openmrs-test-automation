package org.example.openmrs.pages;

import org.example.automation.driver.WebDriverContext;
import org.example.automation.driver.WebDriverWaiter;
import org.example.automation.pages.BasePage;
import org.example.openmrs.pages.locators.OpenMrsPageLocators;
import org.springframework.stereotype.Component;

@Component
public class OpenMrsPage extends BasePage {

    protected OpenMrsPage(
            WebDriverContext webDriverContext,
            WebDriverWaiter waiter
    ) {
        super(webDriverContext, waiter);
    }

    public String getMessage() {
        return findVisible(OpenMrsPageLocators.message()).getText();
    }

    public String getErrorMessage() {
        return findVisible(OpenMrsPageLocators.errorMessage()).getText();
    }
}
