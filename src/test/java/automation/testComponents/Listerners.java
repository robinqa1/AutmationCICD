package automation.testComponents;

import org.testng.ITestListener;
import automation.resources.ExtentReportsNG;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class Listerners extends BaseTest implements ITestListener {

	ExtentReports extent;
	ExtentTest test;
	 ThreadLocal<ExtentTest> extenetTest = new ThreadLocal<ExtentTest> ();
	
    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Test Started: " + result.getName());
        extent = ExtentReportsNG.getReportObject();
      test=  extent.createTest(result.getMethod().getMethodName());
      extenetTest.set(test);
     
        
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test Passed: " + result.getName());
        extenetTest.get().log(Status.PASS, "Test Case pass");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Test Failed: " + result.getName());
        extenetTest.get().fail(result.getThrowable());
        
        try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver")
			        .get(result.getInstance());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
       String filepath = null;
	try {
		filepath = getScreenshot(result.getMethod().getMethodName(), driver);
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	extenetTest.get().addScreenCaptureFromPath(filepath, result.getMethod().getMethodName());
        
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test Skipped: " + result.getName());
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        System.out.println("Test Partially Failed: " + result.getName());
    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println("Execution Started: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("Execution Finished: " + context.getName());
        extent.flush();
        
    }
}