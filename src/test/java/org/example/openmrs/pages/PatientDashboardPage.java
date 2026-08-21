package org.example.openmrs.pages;

import org.example.automation.driver.WebDriverContext;
import org.example.automation.driver.WebDriverWaiter;
import org.example.automation.pages.BasePage;
import org.example.openmrs.pages.locators.PatientDashboardPageLocators;
import org.springframework.stereotype.Component;

@Component
public class PatientDashboardPage extends BasePage {

    protected PatientDashboardPage(
            WebDriverContext webDriverContext,
            WebDriverWaiter waiter
    ) {
        super(webDriverContext, waiter);
    }

    public String patientName() {
        return findVisible(
                PatientDashboardPageLocators.patientName()).getText();
    }
}
