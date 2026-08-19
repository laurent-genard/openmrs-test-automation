package org.example.automation.driver;

import org.example.automation.config.WebDriverProperties;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
public class WebDriverFactory {

    private final WebDriverProperties properties;
    private final BrowserOptionsFactory browserOptionsFactory;

    public WebDriverFactory(
            WebDriverProperties properties,
            BrowserOptionsFactory browserOptionsFactory
    ) {
        this.properties = properties;
        this.browserOptionsFactory = browserOptionsFactory;
    }

    public WebDriver create() {
        WebDriver driver = createDriver();

        try {
            configureDriver(driver);
            return driver;
        } catch (RuntimeException exception) {
            safelyQuit(driver);
            throw exception;
        }
    }

    private WebDriver createDriver() {
        return switch (properties.browser()) {
            case CHROME -> new ChromeDriver(browserOptionsFactory.createChromeOptions());
            case EDGE -> new EdgeDriver(browserOptionsFactory.createEdgeOptions());
            case FIREFOX -> new FirefoxDriver(browserOptionsFactory.createFirefoxOptions());
        };
    }

    private void configureDriver(WebDriver driver) {
        WebDriver.Timeouts timeouts = driver.manage().timeouts();

        // Never use implicit waits -> synchronization belongs in the explicit-wait/Page Object layer.
        timeouts.implicitlyWait(Duration.ZERO);
        timeouts.pageLoadTimeout(properties.pageLoadTimeout());
        timeouts.scriptTimeout(properties.scriptTimeout());

        driver.manage()
                .window()
                .setSize(
                        new Dimension(
                                properties.window().width(),
                                properties.window().height()));
    }

    private void safelyQuit(WebDriver driver) {
        try {
            driver.quit();
        } catch (RuntimeException _) {
            // ignore
        }
    }
}
