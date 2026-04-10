package com.qa.framework.mobile.pages;

import com.qa.framework.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the mobile Login screen.
 *
 * WHY this is separate from the web LoginPage:
 * Mobile locators differ from web — native apps use accessibility IDs or
 * XPath based on UIAutomator (Android) / XCUITest (iOS) attributes, not HTML
 * ids or CSS selectors. Sharing one class would mean conditional logic everywhere.
 * Two thin classes backed by the same BasePage is cleaner.
 *
 * WHY BasePage still works for mobile:
 * Appium drivers implement the same WebDriver interface that Selenium defines.
 * BasePage's WebDriverWait and ExpectedConditions work identically against
 * an AppiumDriver — no changes needed in the base class.
 *
 * Locator strategy note:
 * By.xpath with @resource-id is used here as a placeholder pattern.
 * In Step 5 (Appium capabilities), these will be validated against real
 * device/emulator element trees via Appium Inspector.
 *
 * NOTE: Mobile driver creation currently throws UnsupportedOperationException
 * (see DriverFactory). These page objects are ready; the driver wiring lands in Step 5.
 */
public class LoginPage extends BasePage {

    // --- Locators ---
    // Using xpath with resource-id as a common cross-platform mobile strategy.
    // Android resource-ids follow the pattern: com.example.app:id/element_name
    private static final By USERNAME_INPUT  = By.xpath("//*[@resource-id='com.example.app:id/username']");
    private static final By PASSWORD_INPUT  = By.xpath("//*[@resource-id='com.example.app:id/password']");
    private static final By LOGIN_BUTTON    = By.xpath("//*[@resource-id='com.example.app:id/login_button']");
    private static final By ERROR_MESSAGE   = By.xpath("//*[@resource-id='com.example.app:id/error_message']");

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

    public LoginPage tapLogin() {
        waitAndClick(LOGIN_BUTTON);
        return this;
    }

    /**
     * Convenience method — chains enter + tap in one call.
     * Named tapLogin (not clickLogin) to reflect mobile interaction semantics.
     */
    public LoginPage login(String username, String password) {
        return enterUsername(username)
                .enterPassword(password)
                .tapLogin();
    }

    // --- Queries ---

    public boolean isErrorDisplayed() {
        return isDisplayed(ERROR_MESSAGE);
    }
}
