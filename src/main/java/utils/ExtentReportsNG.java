package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportsNG {

    static ExtentReports extent;

    public static ExtentReports extentConfig(){
            String path = System.getProperty("user.dir") + "//reports/index.html";
            ExtentSparkReporter reporter = new ExtentSparkReporter(path);
            reporter.config().setReportName("ExtentReport");
            reporter.config().setDocumentTitle("ExtentReportDemo");
            extent = new ExtentReports();
            extent.attachReporter(reporter);
            extent.setSystemInfo("Tester","Lavish Kumar");
            return extent;
    }
}
