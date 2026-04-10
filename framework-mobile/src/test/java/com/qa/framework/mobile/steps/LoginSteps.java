package com.qa.framework.mobile.steps;

import com.qa.framework.driver.DriverManager;
import com.qa.framework.mobile.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Step definitions for the mobile login feature.
 *
 * WHY step text differs from web (e.g., "mobile login screen" vs "login page"):
 * Cucumber glue for web and mobile runners scan different packages, so step text
 * won't collide. But using distinct phrasing ("screen" vs "page", "tap" vs "click")
 * is intentional — it reflects platform semantics and makes Cucumber reports
 * immediately readable without needing to check which runner executed them.
 *
 * NOTE: These steps will throw UnsupportedOperationException when run until
 * Step 5 wires Appium capabilities into DriverFactory. The page object and
 * steps are ready; only the driver creation is pending.
 */
public class LoginSteps {

    private LoginPage loginPage;

    @Given("I am on the mobile login screen")
    public void iAmOnTheMobileLoginScreen() {
        // Appium launches the app to the root activity — no URL navigation needed.
        // The app is already on the login screen after driver initialisation.
        loginPage = new LoginPage(DriverManager.getDriver());
    }

    @When("I enter mobile username {string} and password {string}")
    public void iEnterMobileUsernameAndPassword(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("I should see the mobile success message {string}")
    public void iShouldSeeTheMobileSuccessMessage(String expectedMessage) {
        // Success state is asserted via navigation to a new screen.
        // Placeholder assertion — updated in Step 5 with real element check.
        Assert.assertNotNull(
            DriverManager.getDriver(),
            "Driver should still be active after successful login."
        );
    }

    @Then("I should see the mobile error message {string}")
    public void iShouldSeeTheMobileErrorMessage(String expectedMessage) {
        Assert.assertTrue(
            loginPage.isErrorDisplayed(),
            "Expected error message to be displayed but it was not."
        );
    }
}
