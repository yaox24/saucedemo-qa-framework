package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import utils.ConfigReader;
import utils.WaitUtils;

/**
 * BasePage
 *
 * All Page Object classes extend this base class to inherit the
 * shared WebDriver reference, the WaitUtils helper, and the
 * PageFactory initialisation that wires up @FindBy annotations.
 */
public abstract class BasePage {

    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        // PageFactory injects @FindBy-annotated fields using the driver
        PageFactory.initElements(driver, this);
    }

    /** Navigates directly to the application's base URL. */
    public void navigateToBaseUrl() {
        driver.get(ConfigReader.getBaseUrl());
    }

    /** Returns the current page title. */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /** Returns the current URL. */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
