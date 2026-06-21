package stepDefinitions.Hooks;

import Common.Base;
import Common.WebPropertyHelpper;
import Utils.ExtentReportManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.lang.reflect.Method;
import java.time.Duration;

import static Utils.ExtentReportManager.extent;

public class Hooks extends WebPropertyHelpper {
    private WebDriver driver;
    public static ExtentReports extent;
    public static ExtentTest test;

    // This method runs before each scenario
    @Before
    public void setup(Scenario scenario) {
        System.out.println("Launching the browser...");
        browser=properties.getProperty("browser");
        driver = browserLaunch(browser);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        ExtentReportManager.setupReport();
        ExtentReportManager.createTest(scenario.getName());
        ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentReport.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    // This method runs after each scenario
    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {  // Capture screenshot on failure
            TakesScreenshot ts = (TakesScreenshot) driver;
            byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Failed Screenshot");
        }
        if (scenario.isFailed()) {
            ExtentReportManager.test.fail("Scenario Failed: " + scenario.getName());
        } else {
            ExtentReportManager.test.pass("Scenario Passed: " + scenario.getName());
        }
        ExtentReportManager.flushReport();
        System.out.println("Closing the browser...");
        driver.quit();
    }

    @BeforeMethod
    public void setup(Method method) {
        test = extent.createTest(method.getName());  // Capture test case name
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.fail("Test Failed: " + result.getThrowable().getMessage());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test Passed");
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.skip("Test Skipped: " + result.getThrowable().getMessage());
        }
    }
}
