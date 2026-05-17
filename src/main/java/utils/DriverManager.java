package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

/**
 * DriverManager
 *
 * Handles WebDriver lifecycle using a ThreadLocal so that each thread
 * gets its own driver instance (useful if tests are ever run in parallel).
 *
 * WebDriverManager automatically downloads the correct browser driver
 * binary — no manual chromedriver.exe setup needed.
 */
public class DriverManager {

    // ThreadLocal ensures test isolation if parallel execution is enabled
    private static final ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();

    /** Returns the WebDriver for the current thread. */
    public static WebDriver getDriver() {
        return driverThread.get();
    }

    /**
     * Initialises the WebDriver based on the 'browser' value in config.properties.
     * Headless mode is automatically enabled when headless=true (e.g., in CI).
     */
    public static void initDriver() {
        String browser  = ConfigReader.getBrowser().toLowerCase();
        boolean headless = ConfigReader.isHeadless();

        WebDriver driver;

        switch (browser) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions ffOptions = new FirefoxOptions();
                if (headless) ffOptions.addArguments("--headless");
                driver = new FirefoxDriver(ffOptions);
                break;

            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions edgeOptions = new EdgeOptions();
                if (headless) edgeOptions.addArguments("--headless");
                driver = new EdgeDriver(edgeOptions);
                break;

            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();

                chromeOptions.addArguments("--disable-save-password-bubble");
                chromeOptions.addArguments("--disable-features=PasswordLeakDetection");
                chromeOptions.addArguments("--incognito");

                if (headless) {
                    chromeOptions.addArguments("--headless=new");
                    chromeOptions.addArguments("--no-sandbox");
                    chromeOptions.addArguments("--disable-dev-shm-usage");
                    chromeOptions.addArguments("--disable-gpu");
                    chromeOptions.addArguments("--window-size=1920,1080");
                }

                driver = new ChromeDriver(chromeOptions);
                break;
        }

        // Apply implicit wait — driver waits this long before throwing NoSuchElementException
        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(ConfigReader.getImplicitWait())
        );

        // Maximise window for consistent element visibility
        driver.manage().window().maximize();

        driverThread.set(driver);
    }

    /**
     * Quits the browser and cleans up the ThreadLocal reference.
     * Must be called in an @AfterMethod / @After hook to prevent browser leaks.
     */
    public static void quitDriver() {
        WebDriver driver = driverThread.get();
        if (driver != null) {
            driver.quit();
            driverThread.remove();
        }
    }
}
