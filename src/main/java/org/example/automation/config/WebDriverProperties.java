package org.example.automation.config;

import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Min;
import org.example.automation.driver.BrowserType;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;

@ConfigurationProperties(prefix = "test.webdriver")
@Validated
public record WebDriverProperties(
        @DefaultValue("CHROME") BrowserType browser,
        @DefaultValue("false") boolean headless,
        @DefaultValue("30s") Duration pageLoadTimeout,
        @DefaultValue("30s") Duration scriptTimeout,
        @DefaultValue("10s") Duration explicitWaitTimeout,
        @DefaultValue("200ms") Duration pollingInterval,
        @Valid @DefaultValue Window window) {

    @AssertTrue(message = "page-load-timeout must be greater than zero")
    public boolean isPageLoadTimeoutValid() {
        return isPositive(pageLoadTimeout);
    }

    @AssertTrue(message = "script-timeout must be greater than zero")
    public boolean isScriptTimeoutValid() {
        return isPositive(scriptTimeout);
    }

    @AssertTrue(message = "explicit-wait-timeout must be greater than zero")
    public boolean isExplicitWaitTimeoutValid() {
        return isPositive(explicitWaitTimeout);
    }

    @AssertTrue(message = "polling-interval must be greater than zero")
    public boolean isPollingIntervalValid() {
        return isPositive(pollingInterval);
    }

    private static boolean isPositive(Duration duration) {
        return duration != null
                && !duration.isZero()
                && !duration.isNegative();
    }

    public record Window(
            @DefaultValue("1920")
            @Min(value = 1, message = "window width must be greater than zero")
            int width,

            @DefaultValue("1080")
            @Min(value = 1, message = "window height must be greater than zero")
            int height
    ) {}
}
