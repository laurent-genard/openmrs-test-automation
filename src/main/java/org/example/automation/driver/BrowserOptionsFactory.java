package org.example.automation.driver;

import org.example.automation.config.WebDriverProperties;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.chromium.ChromiumOptions;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.springframework.stereotype.Component;

@Component
public class BrowserOptionsFactory {

    private final WebDriverProperties properties;

    public BrowserOptionsFactory(
            WebDriverProperties properties
    ) {
        this.properties = properties;
    }

    public ChromeOptions createChromeOptions() {
        return configureChromiumOptions(new ChromeOptions());
    }

    public EdgeOptions createEdgeOptions() {
        return configureChromiumOptions(new EdgeOptions());
    }

    public FirefoxOptions createFirefoxOptions() {
        FirefoxOptions options = new FirefoxOptions();

        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        options.addPreference("dom.webnotifications.enabled", false);

        if (properties.headless()) {
            options.addArguments("-headless");
        }

        return options;
    }

    private <T extends ChromiumOptions<T>> T configureChromiumOptions(T options) {
        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);

        options.addArguments(
                "--disable-notifications",
                "--disable-popup-blocking");

        if (properties.headless()) {
            options.addArguments(
                    "--headless=new",
                    windowSizeArgument());
        }

        return options;
    }

    private String windowSizeArgument() {
        return "--window-size=%d,%d".formatted(
                properties.window().width(),
                properties.window().height()
        );
    }
}
