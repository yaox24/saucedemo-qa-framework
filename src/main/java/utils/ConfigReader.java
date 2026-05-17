package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * ConfigReader
 *
 * Loads test configuration from config.properties so that settings
 * like base URL, credentials, and browser choice are not hard-coded
 * in test files. Any value can also be overridden at runtime via
 * system properties (e.g., mvn test -Dheadless=true).
 */
public class ConfigReader {

    private static final Properties properties = new Properties();
    private static final String CONFIG_PATH = "src/test/resources/config.properties";

    // Load properties once when the class is first used
    static {
        try (FileInputStream fis = new FileInputStream(CONFIG_PATH)) {
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Could not load config.properties from: " + CONFIG_PATH, e);
        }
    }

    /**
     * Returns the value for the given key.
     * System properties take priority over config.properties values,
     * which allows CI pipelines to override settings (e.g. headless=true).
     */
    public static String get(String key) {
        // Check system properties first (set via -Dkey=value on the CLI)
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isEmpty()) {
            return systemValue;
        }
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property '" + key + "' not found in config.properties");
        }
        return value.trim();
    }

    // ─── Convenience accessors ───────────────────────────────────────────────

    public static String getBaseUrl()          { return get("base.url"); }
    public static String getValidUsername()    { return get("valid.username"); }
    public static String getValidPassword()    { return get("valid.password"); }
    public static String getInvalidUsername()  { return get("invalid.username"); }
    public static String getInvalidPassword()  { return get("invalid.password"); }
    public static String getLockedUsername()   { return get("locked.username"); }
    public static String getBrowser()          { return get("browser"); }
    public static int    getImplicitWait()     { return Integer.parseInt(get("implicit.wait")); }
    public static int    getExplicitWait()     { return Integer.parseInt(get("explicit.wait")); }
    public static String getScreenshotDir()    { return get("screenshot.dir"); }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(get("headless"));
    }
}
