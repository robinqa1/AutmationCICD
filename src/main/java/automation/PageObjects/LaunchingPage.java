package automation.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import automation.abstractmethod.AbstractComponents;

public class LaunchingPage extends AbstractComponents{
	
	WebDriver driver;
	public LaunchingPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}

	
	@FindBy(css="#userEmail")
	WebElement userEmail;
	
	@FindBy(css="#userPassword")
	WebElement passwrod;
	
	@FindBy(css="#login")
	WebElement submitCTA;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMsg;
	
	
	
	public ProductCataloguePage loginIntoWebPortal(String userName, String password) { 
		
		userEmail.sendKeys(userName);
		passwrod.sendKeys(password);
		submitCTA.click();
		ProductCataloguePage productcatalogobj= new ProductCataloguePage(driver);	
		return productcatalogobj;
	}
	
	public String getErrorMsg() {
		
		waitForWebElementToAppear(errorMsg);
		return errorMsg.getText();
	}
	
	public void goToURL() {
		
		driver.get("https://rahulshettyacademy.com/client"); 
		}
	
	
}

