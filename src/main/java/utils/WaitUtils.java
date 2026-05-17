package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * WaitUtils
 *
 * Provides explicit wait helpers built on top of WebDriverWait.
 * Explicit waits are preferred over Thread.sleep() because they
 * wait only as long as necessary, making tests faster and more stable.
 */
public class WaitUtils {

    /**
     * Returns a WebDriverWait configured with the timeout from config.properties.
     */
    private static WebDriverWait getWait(WebDriver driver) {
        return new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
    }

    /** Waits until the element located by the given locator is visible on the page. */
    public static WebElement waitForVisibility(WebDriver driver, By locator) {
        return getWait(driver).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /** Waits until the given WebElement is visible. */
    public static WebElement waitForVisibility(WebDriver driver, WebElement element) {
        return getWait(driver).until(ExpectedConditions.visibilityOf(element));
    }

    /** Waits until the element located by the given locator is clickable. */
    public static WebElement waitForClickability(WebDriver driver, By locator) {
        return getWait(driver).until(ExpectedConditions.elementToBeClickable(locator));
    }

    /** Waits until the given WebElement is clickable. */
    public static WebElement waitForClickability(WebDriver driver, WebElement element) {
        return getWait(driver).until(ExpectedConditions.elementToBeClickable(element));
    }

    /** Waits until the page title contains the expected substring. */
    public static void waitForTitleContains(WebDriver driver, String titleFragment) {
        getWait(driver).until(ExpectedConditions.titleContains(titleFragment));
    }

    /** Waits until the element located by the given locator is no longer visible. */
    public static void waitForInvisibility(WebDriver driver, By locator) {
        getWait(driver).until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }
}
