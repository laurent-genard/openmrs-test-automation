package org.example.automation.driver;

import org.openqa.selenium.WebDriver;
import org.springframework.stereotype.Component;

@Component
public class WebDriverContext {

    private final WebDriverFactory webDriverFactory;
    private final ThreadLocal<WebDriver> driverHolder = new ThreadLocal<>();

    public WebDriverContext(
            WebDriverFactory webDriverFactory
    ) {
        this.webDriverFactory = webDriverFactory;
    }

    public WebDriver getDriver() {
        WebDriver driver = driverHolder.get();

        if (driver == null) {
            driver = webDriverFactory.create();
            driverHolder.set(driver);
        }

        return driver;
    }

    public void quitDriver() {
        WebDriver driver = driverHolder.get();

        try {
            if (driver != null) {
                driver.quit();
            }
        } finally {
            driverHolder.remove();
        }
    }
}
