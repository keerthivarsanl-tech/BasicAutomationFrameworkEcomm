package SeleniumFrameWorkDesign;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import MYLAKE.TestComponents.BaseTest;
import MYLAKE.pageobjects.CartPage;
import MYLAKE.pageobjects.CheckoutPage;
import MYLAKE.pageobjects.ConfirmationPage;
import MYLAKE.pageobjects.OrderPage;
import MYLAKE.pageobjects.ProductCatalogue;

public class submitOrder extends BaseTest {

	@Test
	public void LoginErrorValidation() throws IOException, InterruptedException {

		landingPage.loginApplication("anshika@gmail.com", "Iamki000");
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());

	}

	@Test(dataProvider = "getData", groups = "Purchase")
	public void submitOrder(HashMap<String, String> input) throws IOException, InterruptedException {

		String productName = input.get("productName");

		// Login
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));

		// Add Product
		productCatalogue.addProductToCart(input.get("productName"));

		// Cart Page (method inherited from AbstractComponent)
		CartPage cartPage = productCatalogue.goToCartPage();

		// Verify Product in Cart
		Assert.assertTrue(cartPage.VerifyProductDisplay(productName));

		// Checkout
		CheckoutPage checkoutPage = cartPage.goToCheckout();

		// Select Country
		checkoutPage.selectCountry("India");

		// Submit Order
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();

		// Verify Order Confirmation
		String confirmationMessage = confirmationPage.getConfirmationMessage();

		Assert.assertTrue(confirmationMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

	}

	@Test(dependsOnMethods = "submitOrder")
	public void OrderHistoryTest() {

		// Login
		ProductCatalogue productCatalogue = landingPage.loginApplication("studentn@gmail.com", "Student@1");
		OrderPage ordersPage = productCatalogue.goToOrdersPage();
		Assert.assertTrue(ordersPage.VerifyOrderDisplay("ZARA COAT 3"));
	}
	


	@DataProvider
	public Object[][] getData() throws IOException {
//	    HashMap<String, String> map1 = new HashMap<String, String>();
//	    map1.put("email", "studentn@gmail.com");
// map1.put("password", "Student@1");
// map1.put("productName", "ZARA COAT 3");
//
// HashMap<String, String> map2 = new HashMap<String, String>();
// map2.put("email", "student2@gmail.com");
// map2.put("password", "$B6@FiYkzw.jbWG");
// map2.put("productName", "ADIDAS ORIGINAL");

		List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\MYLAKE\\data\\PurchaseOrder.json");
		return new Object[][] { { data.get(0) }, { data.get(1) } };
	}
}