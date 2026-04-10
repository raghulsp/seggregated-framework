package com.qa.framework.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/**
 * Factory that creates the correct WebDriver instance based on DriverType.
 *
 * WHY Factory pattern:
 * Tests never call `new ChromeDriver()` directly. They ask the factory for a
 * CHROME driver. If ChromeDriver construction changes (new options, remote grid,
 * headless flag from config), only this class changes — zero test changes.
 *
 * WHY NOT Singleton here:
 * DriverFactory creates drivers; DriverManager owns the per-thread instance.
 * Mixing creation and storage in one class violates Single Responsibility.
 *
 * NOTE — Selenium Manager (Selenium 4.6+):
 * No WebDriverManager or manual binary setup needed. Selenium Manager
 * auto-downloads the matching chromedriver/geckodriver on first run.
 */
public class DriverFactory {

    private DriverFactory() {
        // Static factory — no instantiation
    }

    public static WebDriver createDriver(DriverType type) {
        switch (type) {
            case CHROME:
                return new ChromeDriver(buildChromeOptions());
            case FIREFOX:
                return new FirefoxDriver(buildFirefoxOptions());
            case EDGE:
                return new EdgeDriver(buildEdgeOptions());
            case ANDROID:
            case IOS:
                // Mobile driver setup added in Step 5 — requires Appium server
                // and device capabilities loaded from config
                throw new UnsupportedOperationException(
                    "Mobile driver not configured yet. " +
                    "Will be implemented in Step 5 with Appium capabilities.");
            default:
                throw new IllegalArgumentException("Unsupported driver type: " + type);
        }
    }

    private static ChromeOptions buildChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--remote-allow-origins=*");
        return options;
    }

    private static FirefoxOptions buildFirefoxOptions() {
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--start-maximized");
        return options;
    }

    private static EdgeOptions buildEdgeOptions() {
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--start-maximized");
        return options;
    }
}
