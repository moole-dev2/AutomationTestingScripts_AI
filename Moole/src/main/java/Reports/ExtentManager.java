
package Reports;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static synchronized ExtentReports getInstance() {

        if (extent == null) {

            String reportPath = "test-output/ExtentReport.html";

            // Create test-output folder if it does not exist
            try {
                Files.createDirectories(Paths.get("test-output"));
            } catch (IOException e) {
                throw new RuntimeException(
                        "Unable to create report directory", e
                );
            }

            // Configure HTML report
            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter(reportPath);

            sparkReporter.config().setDocumentTitle(
                    "Moole Automation Test Report"
            );

            sparkReporter.config().setReportName(
                    "Moole Selenium Automation Results"
            );

            sparkReporter.config().setEncoding("UTF-8");

            // Create ExtentReports instance
            extent = new ExtentReports();

            extent.attachReporter(sparkReporter);

            // Report information
            extent.setSystemInfo("Project", "Moole");
            extent.setSystemInfo("Automation Tool", "Selenium WebDriver");
            extent.setSystemInfo("Test Framework", "TestNG");
            extent.setSystemInfo("Programming Language", "Java");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("Environment", "QA");
        }

        return extent;
    }
}
