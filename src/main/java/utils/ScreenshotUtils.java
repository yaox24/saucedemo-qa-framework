package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * ScreenshotUtils
 *
 * Captures a screenshot and saves it to the configured directory.
 * Called automatically from the Cucumber @After hook when a scenario fails,
 * and the screenshot is embedded in the ExtentReports HTML report.
 */
public class ScreenshotUtils {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

    /**
     * Takes a screenshot and saves it as a PNG file.
     *
     * @param driver       Active WebDriver instance
     * @param scenarioName Name of the scenario (used in the filename)
     * @return             Path to the saved screenshot file, or null if capture failed
     */
    public static String takeScreenshot(WebDriver driver, String scenarioName) {
        try {
            // Cast driver to TakesScreenshot interface
            TakesScreenshot ts = (TakesScreenshot) driver;
            byte[] screenshotBytes = ts.getScreenshotAs(OutputType.BYTES);

            // Build a timestamped filename — sanitise scenario name for filesystem safety
            String timestamp     = LocalDateTime.now().format(FORMATTER);
            String safeName      = scenarioName.replaceAll("[^a-zA-Z0-9_-]", "_");
            String fileName      = safeName + "_" + timestamp + ".png";

            // Ensure the screenshot directory exists
            String screenshotDir = ConfigReader.getScreenshotDir();
            Path dirPath = Paths.get(screenshotDir);
            Files.createDirectories(dirPath);

            // Write the bytes to disk
            Path filePath = dirPath.resolve(fileName);
            Files.write(filePath, screenshotBytes);

            System.out.println("Screenshot saved: " + filePath.toAbsolutePath());
            return filePath.toAbsolutePath().toString();

        } catch (IOException e) {
            System.err.println("Failed to save screenshot: " + e.getMessage());
            return null;
        }
    }

    /**
     * Takes a screenshot and returns the raw bytes.
     * Used by the Cucumber hooks to embed the image directly into the HTML report.
     */
    public static byte[] takeScreenshotAsBytes(WebDriver driver) {
        try {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) {
            System.err.println("Failed to capture screenshot bytes: " + e.getMessage());
            return new byte[0];
        }
    }
}
