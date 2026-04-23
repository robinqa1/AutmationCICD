package automation.MainClass;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import automation.PageObjects.LaunchingPage;
import automation.testComponents.BaseTest;
import automation.testComponents.Retry;

public class ErrorValidations extends BaseTest{

	
@Test(groups = {"ErrorHandling"}, retryAnalyzer = Retry.class)
public void sumbitOrder() throws IOException, InterruptedException {

	LaunchingPage launchPageObj = launchApplication();
	launchPageObj.loginIntoWebPortal("robin@testmail.com", "Robin@12311");
	String errormsg= launchPageObj.getErrorMsg();
	AssertJUnit.assertEquals("Incorrect email or password.", errormsg);
		

	}

}
