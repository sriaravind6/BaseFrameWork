package Utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.MediaEntityBuilder;

public class ExtentReportManager {
    public static ExtentReports extent;
    public static ExtentTest test;

    public static void setupReport() {
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("target/ExtentReport.html");
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
    }

    public static void createTest(String testName) {
        test = extent.createTest(testName);
    }

    public static void addScreenshotBase64Inline(String stepName, String base64Image) {
        if (test == null) {
            throw new IllegalStateException("Extent test is not initialized. Call createTest() first.");
        }
        test.info(stepName, MediaEntityBuilder.createScreenCaptureFromBase64String(base64Image).build());
    }

    public static void flushReport() {
        extent.flush();
    }
}
