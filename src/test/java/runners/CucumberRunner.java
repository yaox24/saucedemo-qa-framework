package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * CucumberRunner
 *
 * Entry point for running all Cucumber scenarios via TestNG.
 * Extends AbstractTestNGCucumberTests which handles the TestNG
 * integration so no additional configuration is needed.
 *
 * CLI equivalent (runs all scenarios):
 *   mvn test
 *
 * Run only @smoke scenarios:
 *   mvn test -Dcucumber.filter.tags="@smoke"
 *
 * Run with headless Chrome (for CI):
 *   mvn test -Dheadless=true
 */
@CucumberOptions(
    // Where Cucumber looks for .feature files
    features = "src/test/resources/features",

    // Where Cucumber looks for step definitions and hooks
    glue = "steps",

    // Pretty  → readable console output
    // html    → Cucumber's own HTML report
    // json    → machine-readable report (used by some CI dashboards)
    plugin = {
        "pretty",
        "html:test-output/cucumber-report.html",
        "json:test-output/cucumber-report.json",
        // ExtentReports adapter — generates test-output/ExtentReport.html
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    },

    // Prints all available step definitions (useful while developing)
    // Set to true temporarily if you need to debug missing steps
    dryRun = false,

    // Show full stack traces in the report
    monochrome = true
)
public class CucumberRunner extends AbstractTestNGCucumberTests {
    // No additional code needed — the annotations do all the work
}
