package com.qa.framework.web.pages;

import com.qa.framework.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the web Login page.
 *
 * WHY Page Object Model:
 * Tests describe behaviour ("user logs in"); pages describe mechanics ("find the
 * username field, type into it"). If the login form's HTML changes, only this
 * class changes — zero test changes. The locators and interactions are in one place.
 *
 * WHY locators are private static final:
 * Static — they belong to the page definition, not an instance.
 * Final  — a locator should never be reassigned at runtime.
 * Private — step definitions interact through public methods, never raw By locators.
 *           This keeps the abstraction boundary clean.
 *
 * Using https://the-internet.herokuapp.com/login as the target app —
 * a stable public site purpose-built for automation practice.
 */
public class LoginPage extends BasePage {

    // --- Locators ---
    private static final By USERNAME_INPUT = By.id("username");
    private static final By PASSWORD_INPUT = By.id("password");
    private static final By LOGIN_BUTTON   = By.cssSelector("button[type='submit']");
    private static final By ERROR_MESSAGE  = By.id("flash");
    private static final By SUCCESS_MESSAGE = By.id("flash");  // same element, different content

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // --- Actions ---

    public LoginPage enterUsername(String username) {
        waitAndType(USERNAME_INPUT, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        waitAndType(PASSWORD_INPUT, password);
        return this;
    }

    public LoginPage clickLogin() {
        waitAndClick(LOGIN_BUTTON);
        return this;
    }

    /**
     * Convenience method for the happy path — chains enter + click in one call.
     * Step definitions can call this instead of three separate lines.
     */
    public LoginPage login(String username, String password) {
        return enterUsername(username)
                .enterPassword(password)
                .clickLogin();
    }

    // --- Queries ---

    public boolean isErrorDisplayed() {
        return isDisplayed(ERROR_MESSAGE);
    }

    public String getFlashMessage() {
        return getText(SUCCESS_MESSAGE);
    }
}
