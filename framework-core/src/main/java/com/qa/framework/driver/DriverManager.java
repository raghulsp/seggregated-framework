package com.qa.framework.driver;

import org.openqa.selenium.WebDriver;

/**
 * Manages the WebDriver instance per thread using ThreadLocal.
 *
 * WHY ThreadLocal:
 * A plain static field would be shared across all threads — parallel tests
 * would overwrite each other's driver. ThreadLocal gives each thread its own
 * isolated driver instance while keeping the API look like a global accessor.
 *
 * WHY remove() in quitDriver:
 * Thread pools reuse threads. Calling only quit() leaves a stale (dead) driver
 * reference in the ThreadLocal. The next test on that thread would inherit it.
 * remove() clears the slot so the next setUp gets a fresh start.
 */
public class DriverManager {

    private static final ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();

    private DriverManager() {
        // Utility class — no instantiation
    }

    public static void setDriver(WebDriver driver) {
        driverThread.set(driver);
    }

    public static WebDriver getDriver() {
        return driverThread.get();
    }

    public static void quitDriver() {
        WebDriver driver = driverThread.get();
        if (driver != null) {
            driver.quit();
            driverThread.remove();
        }
    }
}
