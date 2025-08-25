package swaglabs.common;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentManager {
    private static ExtentReports extent;
    private static String browserName; // Store browser name from XML

    // Set browser name from XML before report is created
    public static void setBrowserName(String browser) {
        browserName = browser;
    }

    public static ExtentReports getInstance(String className) {
        if (extent == null) {
            String reportPath = System.getProperty("user.dir") + "/reports/ExtentReport_" +className+".html";

            ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
            reporter.config().setReportName("SwagLabs Automation Test Report");
            reporter.config().setDocumentTitle("Test Execution Report");

            extent = new ExtentReports();
            extent.attachReporter(reporter);

            extent.setSystemInfo("Tester", "Sudharshan");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Browser", browserName != null ? browserName : "Not Set");
        }
        return extent;
    }
}
