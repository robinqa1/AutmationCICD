package automation.abstractmethod;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import automation.PageObjects.CartPage;
import automation.PageObjects.OrderPage;

public class AbstractComponents {
	
	WebDriver driver;
	
	public AbstractComponents(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
	} 
	
	
	@FindBy(css="[routerlink*='/dashboard/cart']")
	WebElement cartHeader;
	
	@FindBy(css="[routerlink*='/dashboard/myorders']")
	WebElement orderHeader;
	
	
	public void waitForElementToAppear(By locator) {
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	
	public void waitForWebElementToAppear(WebElement locator) {
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement element = wait.until(ExpectedConditions.visibilityOf(locator));
	}
	
	
	
	public void waitForElementToDisappear(WebElement ele) throws InterruptedException  
	{
		Thread.sleep(1000);
	    //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		//wait.until(ExpectedConditions.invisibilityOf(ele));

	}
	
public CartPage goToCartPage() {
		
		cartHeader.click();
		
		CartPage cartpageObj= new CartPage(driver);
		return cartpageObj;
	}

public OrderPage goToOrdersPage() {
	
	orderHeader.click();
	OrderPage orderpageobj = new OrderPage(driver);
	return orderpageobj;
	
}
	

}
