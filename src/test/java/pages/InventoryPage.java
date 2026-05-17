package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.WaitUtils;

import java.util.List;

/**
 * InventoryPage
 *
 * Represents the products/inventory page shown after a successful login.
 * Handles adding/removing items from the cart and reading cart state.
 */
public class InventoryPage extends BasePage {

    // ─── Element locators ─────────────────────────────────────────────────────

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "inventory_item")
    private List<WebElement> inventoryItems;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartLink;

    // Burger menu elements
    @FindBy(id = "react-burger-menu-btn")
    private WebElement burgerMenuButton;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    // ─── Constructor ──────────────────────────────────────────────────────────

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    // ─── Page actions ─────────────────────────────────────────────────────────

    /** Returns true when the products title is visible — confirms we're on this page. */
    public boolean isOnInventoryPage() {
        try {
            WaitUtils.waitForVisibility(driver, pageTitle);
            return pageTitle.getText().equalsIgnoreCase("Products");
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Adds a product to the cart by its displayed name.
     * Locates the "Add to cart" button within the matching inventory item.
     *
     * @param productName the exact name shown on the product card
     */
    public void addProductToCart(String productName) {
        WebElement addButton = driver.findElement(
            By.xpath("//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']"
                   + "//button[contains(text(),'Add to cart')]")
        );
        WaitUtils.waitForClickability(driver, addButton).click();
    }

    /**
     * Removes a product from the cart via the inventory page button.
     *
     * @param productName the exact name shown on the product card
     */
    public void removeProductFromCart(String productName) {
        WebElement removeButton = driver.findElement(
            By.xpath("//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']"
                   + "//button[contains(text(),'Remove')]")
        );
        WaitUtils.waitForClickability(driver, removeButton).click();
    }

    /**
     * Returns the number shown on the cart badge (top-right icon).
     * Returns 0 if the badge is not visible (empty cart).
     */
    public int getCartItemCount() {
        try {
            WaitUtils.waitForVisibility(driver, cartBadge);
            return Integer.parseInt(cartBadge.getText());
        } catch (Exception e) {
            return 0;
        }
    }

    /** Clicks the shopping cart icon to navigate to the cart page. */
    public void goToCart() {
        WaitUtils.waitForClickability(driver, cartLink).click();
    }

    /** Opens the burger menu and clicks Logout. */
    public void logout() {
        WaitUtils.waitForClickability(driver, burgerMenuButton).click();
        WaitUtils.waitForClickability(driver, logoutLink).click();
    }
}
