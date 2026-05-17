package steps;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;
import utils.ConfigReader;
import utils.DriverManager;

/**
 * CartSteps
 *
 * Step definitions for cart.feature.
 * Re-uses the LoginPage and InventoryPage objects for the shared
 * "Background" steps, and introduces CartPage for cart assertions.
 */
public class CartSteps {

    private LoginPage     loginPage;
    private InventoryPage inventoryPage;
    private CartPage      cartPage;

    // ─── Background / shared steps ────────────────────────────────────────────

    @Given("the user is logged in with valid credentials")
    public void theUserIsLoggedInWithValidCredentials() {
        loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.open();
        loginPage.login(ConfigReader.getValidUsername(), ConfigReader.getValidPassword());
    }

    @Given("the user is on the inventory page")
    public void theUserIsOnTheInventoryPage() {
        inventoryPage = new InventoryPage(DriverManager.getDriver());
        Assert.assertTrue(
            inventoryPage.isOnInventoryPage(),
            "Expected to be on the inventory page."
        );
    }

    // ─── Actions ──────────────────────────────────────────────────────────────

    @When("the user adds {string} to the cart")
    public void theUserAddsProductToCart(String productName) {
        if (inventoryPage == null) {
            inventoryPage = new InventoryPage(DriverManager.getDriver());
        }
        inventoryPage.addProductToCart(productName);
    }

    @When("the user removes {string} from the cart")
    public void theUserRemovesProductFromCart(String productName) {
        inventoryPage.removeProductFromCart(productName);
    }

    @When("the user goes to the cart")
    public void theUserGoesToTheCart() {
        if (inventoryPage == null) {
            inventoryPage = new InventoryPage(DriverManager.getDriver());
        }
        inventoryPage.goToCart();
        cartPage = new CartPage(DriverManager.getDriver());
    }

    @When("the user removes {string} from the cart page")
    public void theUserRemovesProductFromCartPage(String productName) {
        cartPage.removeProduct(productName);
    }

    // ─── Assertions ───────────────────────────────────────────────────────────

    @Then("the cart badge should show {int} item(s)")
    public void theCartBadgeShouldShow(int expectedCount) {
        int actualCount = inventoryPage.getCartItemCount();
        Assert.assertEquals(
            actualCount, expectedCount,
            "Cart badge item count mismatch."
        );
    }

    @Then("the cart should contain {string}")
    public void theCartShouldContain(String productName) {
        if (cartPage == null) {
            cartPage = new CartPage(DriverManager.getDriver());
        }
        Assert.assertTrue(
            cartPage.isProductInCart(productName),
            "Expected cart to contain: " + productName
        );
    }

    @Then("the cart should be empty")
    public void theCartShouldBeEmpty() {
        Assert.assertEquals(
            cartPage.getCartItemCount(), 0,
            "Expected the cart to be empty."
        );
    }
}
