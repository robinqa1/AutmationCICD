package automation.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;





public class ExtentReportsNG {
	
	public static ExtentReports getReportObject()
	{
		
		String path= System.getProperty("user.dir")+"/Reports/index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Web automation results");
		reporter.config().setDocumentTitle("Test Results");
		
		ExtentReports extentreport = new ExtentReports();
		extentreport.attachReporter(reporter);
		extentreport.setSystemInfo("Tester Name", "Robin K");
		return extentreport;
		
		
		
	}

}
