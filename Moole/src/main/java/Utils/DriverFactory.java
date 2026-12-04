
package Utils;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    private static WebDriver driver;

    public static WebDriver getDriver() {
        if (driver == null) {
            try {
                Path downloadPath = Paths.get("target", "downloads")
                        .toAbsolutePath();

                Files.createDirectories(downloadPath);

                Map<String, Object> preferences = new HashMap<>();
                preferences.put("download.default_directory",
                        downloadPath.toString());
                preferences.put("download.prompt_for_download", false);
                preferences.put("safebrowsing.enabled", true);

                ChromeOptions options = new ChromeOptions();
                options.setExperimentalOption("prefs", preferences);

                driver = new ChromeDriver(options);
                driver.manage().window().maximize();

            } catch (Exception e) {
                throw new RuntimeException(
                        "Unable to initialize ChromeDriver", e);
            }
        }

        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
