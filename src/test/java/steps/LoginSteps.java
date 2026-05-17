package steps;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.InventoryPage;
import pages.LoginPage;
import utils.ConfigReader;
import utils.DriverManager;

/**
 * LoginSteps
 *
 * Step definitions that map Gherkin sentences in login.feature
 * to interactions on the LoginPage and InventoryPage.
 */
public class LoginSteps {

    private LoginPage    loginPage;
    private InventoryPage inventoryPage;

    // ─── Background ───────────────────────────────────────────────────────────

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.open();
    }

    // ─── Actions ──────────────────────────────────────────────────────────────

    @When("the user enters valid username and password")
    public void theUserEntersValidUsernameAndPassword() {
        loginPage.enterUsername(ConfigReader.getValidUsername());
        loginPage.enterPassword(ConfigReader.getValidPassword());
    }

    @When("the user enters {string} as username and {string} as password")
    public void theUserEntersCredentials(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @When("the user enters the locked out username and password")
    public void theUserEntersLockedOutCredentials() {
        loginPage.enterUsername(ConfigReader.getLockedUsername());
        loginPage.enterPassword(ConfigReader.get("locked.password"));
    }

    @When("the user clicks the login button")
    public void theUserClicksTheLoginButton() {
        loginPage.clickLoginButton();
    }

    // ─── Assertions ───────────────────────────────────────────────────────────

    @Then("the user should be redirected to the inventory page")
    public void theUserShouldBeRedirectedToTheInventoryPage() {
        inventoryPage = new InventoryPage(DriverManager.getDriver());
        Assert.assertTrue(
            inventoryPage.isOnInventoryPage(),
            "Expected to land on the inventory/products page after login."
        );
    }

    @Then("an error message should be displayed")
    public void anErrorMessageShouldBeDisplayed() {
        Assert.assertTrue(
            loginPage.isErrorDisplayed(),
            "Expected an error message to be displayed on failed login."
        );
    }

    @Then("the error should contain {string}")
    public void theErrorShouldContain(String expectedText) {
        String actualError = loginPage.getErrorMessage();
        Assert.assertTrue(
            actualError.contains(expectedText),
            "Expected error to contain: '" + expectedText + "' but got: '" + actualError + "'"
        );
    }
}
