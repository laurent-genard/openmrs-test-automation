package org.example.automation.pages;

import org.example.automation.driver.WebDriverContext;
import org.example.automation.driver.WebDriverWaiter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.net.URI;

public abstract class BasePage {

    private final WebDriverContext webDriverContext;
    private final WebDriverWaiter waiter;

    protected BasePage(
            WebDriverContext webDriverContext,
            WebDriverWaiter waiter
    ) {
        this.webDriverContext = webDriverContext;
        this.waiter = waiter;
    }

    protected void navigateTo(URI url) {
        webDriverContext.getDriver()
                .navigate()
                .to(url.toString());
    }

    protected WebElement findPresent(By locator) {
        return waiter.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    protected WebElement findVisible(By locator) {
        return waiter.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement findClickable(By locator) {
        return waiter.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void click(By locator) {
        findClickable(locator).click();
    }

    protected void type(By locator, String value) {
        findVisible(locator).sendKeys(value);
    }
}
