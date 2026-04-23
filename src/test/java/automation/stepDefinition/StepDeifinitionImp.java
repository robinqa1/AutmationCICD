package automation.stepDefinition;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.AssertJUnit;

import automation.PageObjects.CartPage;
import automation.PageObjects.CheckoutPage;
import automation.PageObjects.ConfirmationPage;
import automation.PageObjects.LaunchingPage;
import automation.PageObjects.ProductCataloguePage;
import automation.testComponents.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDeifinitionImp extends BaseTest {
	
	public LaunchingPage launchPageObj;
	public ProductCataloguePage productcatalogobj;
	public ConfirmationPage confirmationObj;
	
	
	@Given("I landed on ecommerce page")
	
	public void i_landed_on_ecomm_page() throws IOException  {
		
		launchPageObj= launchApplication();
		
	}

	@Given("^Loggin with username (.+) and password (.+)$")
	public void login_with_email_and_pass(String username, String password) {
		
	
		 productcatalogobj=launchPageObj.loginIntoWebPortal(username,password);
		
	}
	
	@When("^i add product (.+) to cart$")
	public void i_add_prod_to_cart(String productName) throws InterruptedException {
		List<WebElement> products= productcatalogobj.getProductList();
		productcatalogobj.addProductToCart(productName);
	}
	
	@When("^checkout (.+) and submit the order$")
	public void checkout_submit_order(String productName) {
		
     CartPage cartpageObj=productcatalogobj.goToCartPage();
		
		System.out.println("goto cart page done");
		
		boolean match=cartpageObj.VerifyProductDisplay(productName); 
 
		AssertJUnit.assertTrue(match);
		CheckoutPage checkoutpageObj =cartpageObj.goToCheckout();
		checkoutpageObj.selectCountry("india");
		confirmationObj=checkoutpageObj.submitOrder();
		
	}
	
	
	@Then("{string}message is displayed on ConfirmationPage")
	public void msg_displayed_on_confirmationPage(String string)
	{
String confirmationMsg =confirmationObj.getConfirmationMessage();
		
		AssertJUnit.assertTrue(confirmationMsg.equalsIgnoreCase(string));
	}

	
}
