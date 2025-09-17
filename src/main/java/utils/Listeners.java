package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import io.appium.java_client.AppiumDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listeners implements ITestListener {

    ExtentTest test;
    ExtentReports extent = ExtentReportsNG.extentConfig();

        @Override
        public void onTestStart(ITestResult result) {
            test = extent.createTest(result.getMethod().getMethodName());
            System.out.println("Test started: " + result.getName());
        }

        @Override
        public void onTestSuccess(ITestResult result) {
            test.log(Status.PASS,"Test got passed");
            System.out.println("Test passed: " + result.getName());
        }

        @Override
        public void onTestFailure(ITestResult result) {
            test.fail(result.getThrowable());
            test.log(Status.FAIL,"Test got failed");
        }

        @Override
        public void onTestSkipped(ITestResult result) {
            test.log(Status.SKIP, "Test was skipped");
            System.out.println("Test skipped: " + result.getName());
        }


    @Override
        public void onFinish(ITestContext context) {
                extent.flush();
        }

    // Other methods like onTestSkipped, onFinish, etc., can also be implemented
    }

