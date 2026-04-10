package com.qa.framework.web.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * Web test runner — bridges Cucumber with TestNG.
 *
 * HOW IT WORKS:
 * AbstractTestNGCucumberTests is a TestNG test class provided by cucumber-testng.
 * It exposes a @Test method that iterates over all scenarios found in `features`.
 * Surefire picks this up like any TestNG class and executes it.
 *
 * WHY @DataProvider(parallel = true):
 * By default scenarios run sequentially. Overriding scenarios() with parallel=true
 * tells TestNG to run each scenario as a parallel data row — each gets its own
 * thread, and DriverManager's ThreadLocal ensures they don't share drivers.
 *
 * glue paths:
 *   - com.qa.framework.hooks  → Hooks.java (setup/teardown)
 *   - com.qa.framework.web.steps → web-specific step definitions (added in Step 3)
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {
                "com.qa.framework.hooks",
                "com.qa.framework.web.steps"
        },
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",
                "json:target/cucumber-reports/cucumber.json",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        monochrome = true
)
public class WebTestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
