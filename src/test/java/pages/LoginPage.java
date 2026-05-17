package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.WaitUtils;

/**
 * LoginPage
 *
 * Represents the SauceDemo login screen (https://www.saucedemo.com/).
 * All interactions with login UI elements are encapsulated here so
 * that step definitions never manipulate elements directly.
 */
public class LoginPage extends BasePage {

    // ─── Element locators (populated by PageFactory) ──────────────────────────

    @FindBy(id = "user-name")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    // ─── Constructor ──────────────────────────────────────────────────────────

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // ─── Page actions ─────────────────────────────────────────────────────────

    /** Navigates to the login page. */
    public void open() {
        navigateToBaseUrl();
    }

    /** Types the given username into the username field. */
    public void enterUsername(String username) {
        WaitUtils.waitForVisibility(driver, usernameField).clear();
        usernameField.sendKeys(username);
    }

    /** Types the given password into the password field. */
    public void enterPassword(String password) {
        WaitUtils.waitForVisibility(driver, passwordField).clear();
        passwordField.sendKeys(password);
    }

    /** Clicks the Login button. */
    public void clickLoginButton() {
        WaitUtils.waitForClickability(driver, loginButton).click();
    }

    /**
     * Convenience method: fills credentials and clicks Login.
     *
     * @param username the username to enter
     * @param password the password to enter
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    // ─── State queries ────────────────────────────────────────────────────────

    /** Returns true if the error message banner is displayed. */
    public boolean isErrorDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Returns the text of the error message banner. */
    public String getErrorMessage() {
        WaitUtils.waitForVisibility(driver, errorMessage);
        return errorMessage.getText();
    }
}
