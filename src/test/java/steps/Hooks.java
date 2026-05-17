package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.DriverManager;
import utils.ScreenshotUtils;

/**
 * Hooks
 *
 * Cucumber lifecycle hooks that run before and after each scenario.
 * @Before  → starts the browser
 * @After   → captures a screenshot if the scenario failed, then quits the browser
 */
public class Hooks {

    /**
     * Runs before every scenario.
     * Initialises a fresh WebDriver instance.
     */
    @Before
    public void setUp() {
        DriverManager.initDriver();
    }

    /**
     * Runs after every scenario.
     * If the scenario failed, a screenshot is captured and embedded
     * into the Cucumber/ExtentReports HTML report.
     *
     * @param scenario the Cucumber Scenario object (gives us pass/fail status and name)
     */
    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            System.out.println("Scenario FAILED: " + scenario.getName());
            // Embed screenshot bytes directly into the report
            byte[] screenshot = ScreenshotUtils.takeScreenshotAsBytes(DriverManager.getDriver());
            scenario.attach(screenshot, "image/png", scenario.getName() + "_failure");
        }
        DriverManager.quitDriver();
    }
}
