package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.WaitUtils;

/**
 * CheckoutPage
 *
 * Covers both steps of the SauceDemo checkout flow:
 *   Step 1 (/checkout-step-one.html)  — customer information form
 *   Step 2 (/checkout-step-two.html)  — order summary / overview
 *   Complete (/checkout-complete.html) — confirmation screen
 */
public class CheckoutPage extends BasePage {

    // ─── Step 1: Customer information ─────────────────────────────────────────

    @FindBy(id = "first-name")
    private WebElement firstNameField;

    @FindBy(id = "last-name")
    private WebElement lastNameField;

    @FindBy(id = "postal-code")
    private WebElement postalCodeField;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    // ─── Step 2: Overview ─────────────────────────────────────────────────────

    @FindBy(className = "summary_total_label")
    private WebElement totalLabel;

    @FindBy(id = "finish")
    private WebElement finishButton;

    // ─── Confirmation ─────────────────────────────────────────────────────────

    @FindBy(className = "complete-header")
    private WebElement confirmationHeader;

    @FindBy(className = "title")
    private WebElement pageTitle;

    // ─── Constructor ──────────────────────────────────────────────────────────

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    // ─── Step 1 actions ───────────────────────────────────────────────────────

    /** Fills in the customer information form and clicks Continue. */
    public void fillCustomerInfo(String firstName, String lastName, String postalCode) {
        WaitUtils.waitForVisibility(driver, firstNameField).clear();
        firstNameField.sendKeys(firstName);
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
        postalCodeField.clear();
        postalCodeField.sendKeys(postalCode);
    }

    /** Clicks the Continue button on step 1. */
    public void clickContinue() {
        WaitUtils.waitForClickability(driver, continueButton).click();
    }

    /** Returns the error message text shown when required fields are missing. */
    public String getErrorMessage() {
        WaitUtils.waitForVisibility(driver, errorMessage);
        return errorMessage.getText();
    }

    // ─── Step 2 actions ───────────────────────────────────────────────────────

    /** Returns true when we are on the checkout overview page. */
    public boolean isOnOverviewPage() {
        try {
            WaitUtils.waitForVisibility(driver, pageTitle);
            return pageTitle.getText().equalsIgnoreCase("Checkout: Overview");
        } catch (Exception e) {
            return false;
        }
    }

    /** Returns the total price string displayed in the summary (e.g. "Total: $32.39"). */
    public String getOrderTotal() {
        WaitUtils.waitForVisibility(driver, totalLabel);
        return totalLabel.getText();
    }

    /** Clicks the Finish button to place the order. */
    public void clickFinish() {
        WaitUtils.waitForClickability(driver, finishButton).click();
    }

    // ─── Confirmation actions ─────────────────────────────────────────────────

    /** Returns true when the order confirmation header is visible. */
    public boolean isOrderConfirmed() {
        try {
            WaitUtils.waitForVisibility(driver, confirmationHeader);
            return confirmationHeader.getText().equalsIgnoreCase("Thank you for your order!");
        } catch (Exception e) {
            return false;
        }
    }

    /** Returns the confirmation header text. */
    public String getConfirmationMessage() {
        WaitUtils.waitForVisibility(driver, confirmationHeader);
        return confirmationHeader.getText();
    }
}
