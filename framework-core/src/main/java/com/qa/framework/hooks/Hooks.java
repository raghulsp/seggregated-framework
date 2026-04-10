package com.qa.framework.hooks;

import com.qa.framework.driver.DriverFactory;
import com.qa.framework.driver.DriverManager;
import com.qa.framework.driver.DriverType;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

/**
 * Cucumber Hooks — replaces TestNG @BeforeMethod/@AfterMethod.
 *
 * WHY Cucumber Hooks over TestNG lifecycle:
 * Cucumber Hooks receive the Scenario object, which lets us attach screenshots,
 * read tags (@smoke, @regression), and react to scenario outcome — none of
 * which is available in a plain TestNG @BeforeMethod.
 *
 * WHY this class lives in framework-core:
 * Hooks are shared infrastructure. Both framework-web and framework-mobile
 * runners point their `glue` at "com.qa.framework.hooks" to pick this up.
 * One class handles setup/teardown for all platforms.
 *
 * @Before order = 0 runs FIRST  (lower number = earlier)
 * @After  order = 0 runs LAST   (lower number = later in teardown)
 *
 * NOTE: DriverType is hardcoded to CHROME for now.
 * Step 6 (ConfigReader) will make this driven by config/environment variable.
 */
public class Hooks {

    @Before(order = 0)
    public void setUp(Scenario scenario) {
        System.out.println("[SETUP] Scenario: " + scenario.getName());
        System.out.println("[SETUP] Tags: " + scenario.getSourceTagNames());

        WebDriver driver = DriverFactory.createDriver(DriverType.CHROME);
        DriverManager.setDriver(driver);
    }

    @After(order = 0)
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            captureScreenshot(scenario);
        }
        System.out.println("[TEARDOWN] Scenario: " + scenario.getName()
            + " | Status: " + scenario.getStatus());
        DriverManager.quitDriver();
    }

    /**
     * Attaches a PNG screenshot to the Cucumber/Allure report on failure.
     * Uses Selenium's TakesScreenshot — works for both browser and Appium drivers.
     */
    private void captureScreenshot(Scenario scenario) {
        WebDriver driver = DriverManager.getDriver();
        if (driver instanceof TakesScreenshot) {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Failure: " + scenario.getName());
        }
    }
}
