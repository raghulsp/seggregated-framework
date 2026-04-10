package com.qa.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Base class for all Page Objects.
 *
 * WHY this exists:
 * Every page needs a driver and explicit waits. Without a base class, each page
 * would duplicate `new WebDriverWait(driver, ...)` and raw `findElement` calls.
 * BasePage centralises that — child pages inherit the wait and only describe
 * their own elements and actions.
 *
 * WHY explicit waits (not implicit):
 * Implicit waits are global and interact badly with ExpectedConditions — mixing
 * them can double-wait or mask real timing issues. Explicit waits are scoped to
 * a single interaction and express intent clearly ("wait until clickable").
 *
 * WHY protected driver (not private):
 * Child pages occasionally need the driver directly (e.g., navigating, executing
 * JavaScript). Making it private would force them to call DriverManager again,
 * breaking the constructor-injection pattern.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    private final WebDriverWait wait;

    private static final int DEFAULT_TIMEOUT_SECONDS = 10;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT_SECONDS));
    }

    /**
     * Waits until the element is clickable, then clicks it.
     * "Clickable" means visible AND enabled — guards against clicking a greyed-out button.
     */
    protected void waitAndClick(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    /**
     * Waits until the element is visible, clears any existing value, then types.
     * Always clears first — avoids appending to pre-filled fields in re-run scenarios.
     */
    protected void waitAndType(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Waits until the element is visible and returns it.
     * Use when you need the element itself (e.g., to assert an attribute).
     */
    protected WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Waits for the element to be visible and returns its trimmed text content.
     */
    protected String getText(By locator) {
        return waitForVisible(locator).getText().trim();
    }

    /**
     * Returns true if the element is present in the DOM and visible — false otherwise.
     * Does NOT throw — safe to use in assertions without try/catch in the test.
     */
    protected boolean isDisplayed(By locator) {
        try {
            return waitForVisible(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
