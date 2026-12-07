
package Reports;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class ExtentReportListener implements ITestListener {

    private static ExtentReports extent;

    // One report test entry per executing test thread
    private static ThreadLocal<ExtentTest> extentTest =
            new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {

        extent = ExtentManager.getInstance();

        System.out.println("Extent Report Started");
    }

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest test = extent.createTest(
                result.getMethod().getMethodName()
        );

        test.assignCategory(
                result.getTestClass().getName()
        );

        extentTest.set(test);

        extentTest.get().log(
                Status.INFO,
                "Test execution started"
        );
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        extentTest.get().log(
                Status.PASS,
                "Test Passed Successfully"
        );

        extentTest.remove();
    }

    @Override
    public void onTestFailure(ITestResult result) {

        extentTest.get().log(
                Status.FAIL,
                "Test Failed"
        );

        if (result.getThrowable() != null) {

            extentTest.get().fail(result.getThrowable());
        }

        extentTest.remove();
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        extentTest.get().log(
                Status.SKIP,
                "Test Skipped"
        );

        if (result.getThrowable() != null) {

            extentTest.get().skip(result.getThrowable());
        }

        extentTest.remove();
    }

    @Override
    public void onFinish(ITestContext context) {

        if (extent != null) {

            extent.flush();

            System.out.println(
                    "Extent Report Generated Successfully"
            );
        }
    }

    public static ExtentTest getTest() {

        return extentTest.get();
    }
}
