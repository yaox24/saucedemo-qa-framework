package steps;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.InventoryPage;
import utils.ConfigReader;
import utils.DriverManager;

/**
 * LogoutSteps
 *
 * Step definitions for logout.feature.
 * Login/inventory steps are shared with CartSteps via Cucumber's
 * shared step definition scanning — no duplication needed.
 */
public class LogoutSteps {

    private InventoryPage inventoryPage;

    // ─── Actions ──────────────────────────────────────────────────────────────

    @When("the user clicks logout from the menu")
    public void theUserClicksLogout() {
        inventoryPage = new InventoryPage(DriverManager.getDriver());
        inventoryPage.logout();
    }

    // ─── Assertions ───────────────────────────────────────────────────────────

    @Then("the user should be redirected to the login page")
    public void theUserShouldBeRedirectedToLoginPage() {
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        Assert.assertEquals(
            currentUrl,
            ConfigReader.getBaseUrl(),
            "Expected to be redirected to the login page after logout."
        );
    }
}
