package org.example.automation.pages;

import org.example.automation.driver.WebDriverContext;
import org.example.automation.driver.WebDriverWaiter;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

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

    protected WebElement findVisible(By locator) {
        return waiter.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement findClickable(By locator) {
        return waiter.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void waitUntilInvisible(By locator) {
        waiter.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    protected String waitUntilValueIsNotBlank(By locator) {
        return waiter.until(driver -> {
            String value = driver.findElement(locator)
                    .getDomProperty("value");

            return value != null && !value.isBlank()
                    ? value
                    : null;
        });
    }

    protected void click(By locator) {
        findClickable(locator).click();
    }

    protected void type(By locator, String value) {
        findVisible(locator).sendKeys(value);
    }

    protected void selectByVisibleText(By locator, String text) {
        WebElement element = findVisible(locator);
        new Select(element).selectByVisibleText(text);
    }

    protected void setChecked(By locator, boolean checked) {
        WebElement element = findClickable(locator);
        if (element.isSelected() != checked) {
            element.click();
        }
    }

    protected boolean isPresent(By locator) {
        return !webDriverContext.getDriver()
                .findElements(locator)
                .isEmpty();
    }

    public boolean isDisplayed(By locator) {
        try {
            waiter.until(ExpectedConditions.presenceOfElementLocated(locator));
            return true;
        } catch (TimeoutException _) {
            return false;
        }
    }

    protected void executeJavaScript(String script, Object... arguments) {
        ((JavascriptExecutor) webDriverContext.getDriver())
                .executeScript(script, arguments);
    }
}
