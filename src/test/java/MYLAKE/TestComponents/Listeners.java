package MYLAKE.TestComponents;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import MYLAKE.resources.ExtentReporterNG;

public class Listeners extends BaseTest implements ITestListener {

    ExtentReports extent = ExtentReporterNG.getReportObject();

    // Thread-safe ExtentTest
    ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    WebDriver driver;

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest test = extent.createTest(result.getMethod().getMethodName());

        // Store ExtentTest for current thread
        extentTest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        extentTest.get().log(Status.PASS, "Test Passed Successfully");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        extentTest.get().fail(result.getThrowable());

        try {

            driver = (WebDriver) result.getTestClass()
                    .getRealClass()
                    .getField("driver")
                    .get(result.getInstance());

            String screenshotPath =
                    getScreenshot(result.getMethod().getMethodName(), driver);

            extentTest.get().addScreenCaptureFromPath(
                    screenshotPath,
                    result.getMethod().getMethodName());

        } catch (Exception e) {

            extentTest.get().log(
                    Status.FAIL,
                    "Unable to capture screenshot : " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        extentTest.get().log(Status.SKIP, "Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {

        extent.flush();
    }
}