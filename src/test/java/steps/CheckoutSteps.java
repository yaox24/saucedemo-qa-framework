package steps;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.CheckoutPage;
import utils.DriverManager;

/**
 * CheckoutSteps
 *
 * Step definitions for checkout.feature.
 * Cart/login steps are handled in CartSteps; this class covers
 * only the checkout-specific interactions.
 */
public class CheckoutSteps {

    private CheckoutPage checkoutPage;

    // ─── Actions ──────────────────────────────────────────────────────────────

    @When("the user clicks checkout")
    public void theUserClicksCheckout() {
        // CartPage is already initialised by CartSteps; create CheckoutPage here
        checkoutPage = new CheckoutPage(DriverManager.getDriver());
        // We need to click the checkout button on the cart page
        // Re-use the existing cart page's checkout click via direct navigation
        DriverManager.getDriver()
            .findElement(org.openqa.selenium.By.id("checkout"))
            .click();
    }

    @When("the user fills in first name {string}, last name {string}, postal code {string}")
    public void theUserFillsInCustomerInfo(String firstName, String lastName, String postalCode) {
        checkoutPage.fillCustomerInfo(firstName, lastName, postalCode);
    }

    @When("the user clicks continue")
    public void theUserClicksContinue() {
        checkoutPage.clickContinue();
    }

    @When("the user clicks continue without filling in the form")
    public void theUserClicksContinueWithoutForm() {
        checkoutPage.clickContinue();
    }

    @When("the user clicks finish")
    public void theUserClicksFinish() {
        checkoutPage.clickFinish();
    }

    // ─── Assertions ───────────────────────────────────────────────────────────

    @Then("the user should be on the checkout overview page")
    public void theUserShouldBeOnCheckoutOverview() {
        Assert.assertTrue(
            checkoutPage.isOnOverviewPage(),
            "Expected to be on the Checkout Overview page."
        );
    }

    @Then("the order should be confirmed with {string}")
    public void theOrderShouldBeConfirmed(String expectedMessage) {
        Assert.assertTrue(
            checkoutPage.isOrderConfirmed(),
            "Expected order confirmation message to be displayed."
        );
        Assert.assertEquals(
            checkoutPage.getConfirmationMessage(),
            expectedMessage,
            "Confirmation message mismatch."
        );
    }

    @Then("a form error message should be displayed")
    public void aFormErrorMessageShouldBeDisplayed() {
        String error = checkoutPage.getErrorMessage();
        Assert.assertNotNull(error, "Expected a form error message.");
        Assert.assertFalse(error.isEmpty(), "Error message should not be empty.");
    }

    @Then("the form error should contain {string}")
    public void theFormErrorShouldContain(String expectedText) {
        String actualError = checkoutPage.getErrorMessage();
        Assert.assertTrue(
            actualError.contains(expectedText),
            "Expected form error to contain: '" + expectedText + "' but got: '" + actualError + "'"
        );
    }
}
