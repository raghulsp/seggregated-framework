package com.qa.framework.web.steps;

import com.qa.framework.driver.DriverManager;
import com.qa.framework.web.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Step definitions for login.feature.
 *
 * WHY steps talk to Page Objects, not the driver directly:
 * Steps express WHAT the test does ("I log in"). Page Objects express HOW
 * ("find the username field, type, click submit"). If the page changes, only
 * LoginPage changes — not every step that touches the login form.
 *
 * WHY LoginPage is instantiated here (not injected):
 * Cucumber creates a new instance of each step class per scenario. Constructing
 * LoginPage here keeps it scoped to the scenario. Step 6 will introduce PicoContainer
 * for sharing page objects across multiple step classes without passing them manually.
 *
 * WHY DriverManager.getDriver() (not a field):
 * Hooks.setUp() runs @Before this step class is used — the driver is guaranteed
 * to exist by the time any step method executes. Getting it from DriverManager
 * keeps steps decoupled from how the driver was created.
 */
public class LoginSteps {

    private static final String LOGIN_URL = "https://the-internet.herokuapp.com/login";

    private LoginPage loginPage;

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        loginPage = new LoginPage(DriverManager.getDriver());
        DriverManager.getDriver().get(LOGIN_URL);
    }

    @When("I enter username {string} and password {string}")
    public void iEnterUsernameAndPassword(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("I should see the success message {string}")
    public void iShouldSeeTheSuccessMessage(String expectedMessage) {
        String actualMessage = loginPage.getFlashMessage();
        Assert.assertTrue(
            actualMessage.contains(expectedMessage),
            "Expected flash message to contain: \"" + expectedMessage + "\" but got: \"" + actualMessage + "\""
        );
    }

    @Then("I should see the error message {string}")
    public void iShouldSeeTheErrorMessage(String expectedMessage) {
        Assert.assertTrue(
            loginPage.isErrorDisplayed(),
            "Expected error message to be displayed but it was not."
        );
        String actualMessage = loginPage.getFlashMessage();
        Assert.assertTrue(
            actualMessage.contains(expectedMessage),
            "Expected flash message to contain: \"" + expectedMessage + "\" but got: \"" + actualMessage + "\""
        );
    }
}
