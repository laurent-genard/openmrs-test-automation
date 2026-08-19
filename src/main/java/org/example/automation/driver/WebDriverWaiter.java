package org.example.automation.driver;

import org.example.automation.config.WebDriverProperties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class WebDriverWaiter {

    private final WebDriverContext webDriverContext;
    private final WebDriverProperties properties;

    public WebDriverWaiter(
            WebDriverContext webDriverContext,
            WebDriverProperties properties
    ) {
        this.webDriverContext = webDriverContext;
        this.properties = properties;
    }

    public <T> T until(Function<WebDriver, T> condition) {
        return createWait().until(condition);
    }

    private FluentWait<WebDriver> createWait() {
        return new WebDriverWait(
                webDriverContext.getDriver(),
                properties.explicitWaitTimeout()
        ).pollingEvery(properties.pollingInterval());
    }
}
