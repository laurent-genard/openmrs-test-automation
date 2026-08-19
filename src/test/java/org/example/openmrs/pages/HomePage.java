package org.example.openmrs.pages;

import org.example.automation.driver.WebDriverContext;
import org.example.automation.driver.WebDriverWaiter;
import org.example.automation.pages.BasePage;
import org.example.openmrs.pages.locators.HomePageLocators;
import org.springframework.stereotype.Component;

@Component
public class HomePage extends BasePage {

    protected HomePage(
            WebDriverContext webDriverContext,
            WebDriverWaiter waiter
    ) {
        super(webDriverContext, waiter);
    }

    public String getWelcomeMessage() {
        return findVisible(HomePageLocators.welcomeMessage()).getText();
    }
}
