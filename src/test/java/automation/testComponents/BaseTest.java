package automation.testComponents;

import java.io.File;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import automation.PageObjects.LaunchingPage;

public class BaseTest {
	
	public WebDriver driver;
	public LaunchingPage launchPageObj;
	public WebDriver intializeDriver() throws IOException {
	
		
		Properties prop =new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"//src//main//java//automation//resources//GlobalData.properties");
		prop.load(fis);
		
		String browserName= System.getProperty("browser")!=null ? System.getProperty("browser") : prop.getProperty("browser");
		

		if (browserName.contains("chrome")) {
		    ChromeOptions options = new ChromeOptions();

		    // Headless mode (recommended way in modern Chrome)
		    if (browserName.toLowerCase().contains("headless")) {
		        options.addArguments("--headless=new");     // Modern headless mode (better compatibility)
		        options.addArguments("--window-size=1140,990"); // Keep your custom size
		    }

		   

		    driver = new ChromeDriver(options);
		}
		
		else if(browserName.equalsIgnoreCase("firefox")) {
			
			 driver = new FirefoxDriver();
			
			 
		}
		
		else if (browserName.equalsIgnoreCase("edge")){
			 driver = new EdgeDriver(); 
			
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;
		
	}
	
	public String getScreenshot(String TestCaseName, WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		File file=new File(System.getProperty("user.dir")+"/reports/"+TestCaseName+".png");
		FileUtils.copyFile(source,file);
		return System.getProperty("user.dir")+"/reports/"+TestCaseName+".png";
	}
	
	@BeforeMethod
	public LaunchingPage launchApplication() throws IOException
	
	{
		driver=intializeDriver();
		LaunchingPage launchPageObj = new LaunchingPage(driver);
		launchPageObj.goToURL();
		return launchPageObj;
		
	}
	
	@AfterMethod
	public void closeBrowser() {
		driver.close();
	}

}
