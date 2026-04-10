package com.qa.framework.mobile.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * Mobile test runner — same bridge pattern as WebTestRunner.
 *
 * glue paths:
 *   - com.qa.framework.hooks  → shared Hooks.java (setup/teardown)
 *   - com.qa.framework.mobile.steps → mobile-specific step definitions
 *
 * NOTE: Hooks.java throws UnsupportedOperationException for ANDROID/IOS
 * until Step 5 (Mobile Driver) is complete. Mobile scenarios will fail fast
 * with a clear message rather than silently misbehaving.
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {
                "com.qa.framework.hooks",
                "com.qa.framework.mobile.steps"
        },
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",
                "json:target/cucumber-reports/cucumber.json",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        monochrome = true
)
public class MobileTestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
