package Utils;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class CustomListener extends UtilClass implements ITestListener{
    
	WebDriver driver;
	
	public ExtentSparkReporter objSparkReporter;
	public ExtentReports objExtent;
	public ExtentTest objTest;
	
	
	@Override 
	public void onStart(ITestContext context) {
		     String reportPath = System.getProperty("user.dir") + "/reports/ExtentReport.html";
		     objSparkReporter = new ExtentSparkReporter(reportPath);
		     objSparkReporter.config().setDocumentTitle("RT Connect Automation Report");
		     objSparkReporter.config().setReportName("Regression Testing Report");
		     objSparkReporter.config().setTheme(Theme.STANDARD);
		     
		     objExtent = new ExtentReports();
		     objExtent.attachReporter(objSparkReporter);
		     objExtent.setSystemInfo("Environment Name", "Prod Dev");
		     
		  }
	
	   @Override
        public void onTestFailure(ITestResult result) {
		   objTest = objExtent.createTest(result.getName());
		   objTest.log(Status.FAIL, "Test Case Failed");
		  // String scrShot = takeScreenShot();
		   //objTest.addScreenCaptureFromPath(scrShot);
        }
	   @Override
	   public void onTestSuccess(ITestResult result) {
		   objTest = objExtent.createTest(result.getName());
		   objTest.log(Status.PASS, "Test Case Passed");
		  }
	  
	   @Override	
	   public void onTestSkipped(ITestResult result) {
		   objTest = objExtent.createTest(result.getName());
		   objTest.log(Status.SKIP, "Test Case Passed");
		  }
	   @Override
	   public void onFinish(ITestContext context) {
		   objExtent.flush();
	   }
	   
}
