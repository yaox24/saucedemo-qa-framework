package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.WaitUtils;

import java.util.List;

/**
 * CartPage
 *
 * Represents the shopping cart page (/cart.html).
 * Provides actions for reviewing cart contents and proceeding to checkout.
 */
public class CartPage extends BasePage {

    // ─── Element locators ─────────────────────────────────────────────────────

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    // ─── Constructor ──────────────────────────────────────────────────────────

    public CartPage(WebDriver driver) {
        super(driver);
    }

    // ─── Page actions ─────────────────────────────────────────────────────────

    /** Returns true when the cart title is visible. */
    public boolean isOnCartPage() {
        try {
            WaitUtils.waitForVisibility(driver, pageTitle);
            return pageTitle.getText().equalsIgnoreCase("Your Cart");
        } catch (Exception e) {
            return false;
        }
    }

    /** Returns the number of items currently in the cart. */
    public int getCartItemCount() {
        return cartItems.size();
    }

    /**
     * Checks whether a product with the given name is listed in the cart.
     *
     * @param productName the exact product name to look for
     */
   public boolean isProductInCart(String productName) {
        try {
            By productLocator = By.xpath("//div[contains(@class,'inventory_item_name') and normalize-space()='" + productName + "']");
            WebElement product = WaitUtils.waitForVisibility(driver, productLocator);
            return product.isDisplayed();
        } catch (Exception e) {
            System.out.println("Product not found in cart: " + productName);
            return false;
        }
    }  

    /**
     * Removes a product from the cart page.
     *
     * @param productName the exact name of the product to remove
     */
    public void removeProduct(String productName) {
        WebElement removeButton = driver.findElement(
            By.xpath("//div[text()='" + productName + "']/ancestor::div[@class='cart_item']"
                   + "//button[contains(text(),'Remove')]")
        );
        WaitUtils.waitForClickability(driver, removeButton).click();
    }

    /** Clicks the Checkout button to begin the checkout flow. */
    public void clickCheckout() {
        WaitUtils.waitForClickability(driver, checkoutButton).click();
    }

    /** Clicks Continue Shopping to return to the inventory page. */
    public void clickContinueShopping() {
        WaitUtils.waitForClickability(driver, continueShoppingButton).click();
    }
}
