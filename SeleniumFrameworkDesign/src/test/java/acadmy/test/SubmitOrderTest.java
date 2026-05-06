package acadmy.test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import acadmy.TestComponents.BaseTest;
import acadmy.pageObjects.CartPage;
import acadmy.pageObjects.CheckOutPage;
import acadmy.pageObjects.ConfirmationPage;
import acadmy.pageObjects.LandingPage;
import acadmy.pageObjects.OrderPage;
import acadmy.pageObjects.ProductCatalog;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrderTest extends BaseTest {
	// String productName = "ZARA COAT 3";

	@Test(dataProvider = "getData", groups = { "Purchase" })
	public void submitOrder(HashMap<String, String> input) throws IOException, InterruptedException {

		// here we only returning to product catalog
		ProductCatalog productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
		// check all products list and name and which product we want to add to cart
		// using stream to find elements in Products Page
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("product"));
		CartPage cartPage = productCatalogue.goToCartPage();
		// validating Cart
		Boolean match = cartPage.VerifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		// Payment Page
		CheckOutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		String confirmMessage = confirmationPage.getConfirmationMessage();
		// ThankYou Page
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(confirmMessage), "THANKYOU FOR THE ORDER");
	}
	// Dependency test
	// To verify ZARA order is displaying in orders page

	@Test(dependsOnMethods = { "submitOrder" })
	public void OrderHistory(String email, String password, String productName) {
		ProductCatalog productCatalogue = landingPage.loginApplication(email, password);
		OrderPage ordersPage = productCatalogue.goToOrderPage();
		Assert.assertTrue(ordersPage.VerifyOrderDisplay(productName));
	}

	// Extends Reports

	// Data Provider
	@DataProvider
	public Object[][] getData() throws IOException {
//		HashMap<String, String> map = new HashMap<String, String>();
//		map.put("email", "email@1gmail.com");
//		map.put("password", "Player@1234");
//		map.put("product", "ZARA COAT 3");
//		HashMap<String, String> map1 = new HashMap<String, String>();
//		map1.put("email", "email@1gmail.com");
//		map1.put("password", "Player@1234");
//		map1.put("product", "ADIDAS ORIGINAL");

		// data from JSON File
		List<HashMap<String, String>> data = getJsonDataToMap(
				System.getProperty("user.dir") + "//src//test//java//acadmy//test//data//PurchaseOrder.json");
		return new Object[][] { { data.get(0) }, { data.get(1) } };
	}
	/*
	 * @DataProvider public Object[][] getData() {
	 * 
	 * return new Object[][] { { "email@1gmail.com", "Player@1234","ZARA COAT 3" },
	 * { "email2@gmail.com", "Player@12" ,"ADIDAS ORIGNAL"} }; }
	 */

}
