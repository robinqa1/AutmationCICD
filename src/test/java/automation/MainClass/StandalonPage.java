package automation.MainClass;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import automation.PageObjects.CartPage;
import automation.PageObjects.CheckoutPage;
import automation.PageObjects.ConfirmationPage;
import automation.PageObjects.LaunchingPage;
import automation.PageObjects.OrderPage;
import automation.PageObjects.ProductCataloguePage;
import automation.testComponents.BaseTest;

public class StandalonPage extends BaseTest{

	 String productName = "ZARA COAT 3";
	
@Test(dataProvider = "getData", groups = {"Purchase"})
public void sumbitOrder(String email, String password, String productName) throws IOException, InterruptedException {

		
	
//		String loginSucessAlert = "Login Successfully";
//		String atcSuccessAlert = "product added to cart";
//		String orderSuccessMsg="Thankyou for the order."; 
	

		LaunchingPage launchPageObj = launchApplication();
		ProductCataloguePage productcatalogobj=launchPageObj.loginIntoWebPortal(email,password);

		System.out.println("login successful");
		List<WebElement> products= productcatalogobj.getProductList();
		productcatalogobj.addProductToCart(productName);
		CartPage cartpageObj=productcatalogobj.goToCartPage();
		
		System.out.println("goto cart page done");
		
		boolean match=cartpageObj.VerifyProductDisplay(productName); 
 
		AssertJUnit.assertTrue(match);
		CheckoutPage checkoutpageObj =cartpageObj.goToCheckout();
		checkoutpageObj.selectCountry("india");
		ConfirmationPage confirmationObj=checkoutpageObj.submitOrder();
		String confirmationMsg =confirmationObj.getConfirmationMessage();
		
		AssertJUnit.assertTrue(confirmationMsg.equalsIgnoreCase("Thankyou for the order."));
		
		System.out.println("order complete here"); 
	
	}

@Test(dependsOnMethods = {"sumbitOrder"})

public void OrderHistoryPage() throws IOException {
	
	LaunchingPage launchPageObj = launchApplication();
	
	ProductCataloguePage productcatalogobj=launchPageObj.loginIntoWebPortal("robin@testmail.com", "Robin@123");
	OrderPage orderpageobj=productcatalogobj.goToOrdersPage();
	boolean status=orderpageobj.verifyOrderDisplay(productName);
	Assert.assertTrue(status);
	
	
}


@DataProvider
public Object[][] getData() {
	
	return new Object[][] {{"robin@testmail.com","Robin@123","ZARA COAT 3"}, {"robby@testemail.com","Robin@123","iphone 13 pro"}};
}


}
