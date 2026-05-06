package acadmy.test;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import acadmy.TestComponents.BaseTest;
import acadmy.pageObjects.CartPage;
import acadmy.pageObjects.CheckOutPage;
import acadmy.pageObjects.ConfirmationPage;
import acadmy.pageObjects.ProductCatalog;

public class Errorvalidation extends BaseTest {

	@Test(groups = {"Errorhandling"})
	public void LoginErrorValidation() throws IOException, InterruptedException {
		landingPage.loginApplication("email@gmail.com", "Player1234");
		Assert.assertEquals("Incorrect  password", landingPage.getErrorMessage());
	}

	@Test
	public void ProductErrorValidation() throws IOException, InterruptedException {
		String productName = "ZARA COAT 3";
		// here we only returning to product catalog
		ProductCatalog productCatalogue = landingPage.loginApplication("email@1gmail.com", "Player@1234");
		// check all products list and name and which product we want to add to cart
		// using stream to find elements in Products Page
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goToCartPage();
		// validating Cart
		Boolean match = cartPage.VerifyProductDisplay(productName);
		Assert.assertTrue(match);
	}
}
