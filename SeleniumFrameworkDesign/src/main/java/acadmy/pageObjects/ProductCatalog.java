package acadmy.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import acadmy.AbstractComponents.AbstractComponent;

public class ProductCatalog extends AbstractComponent {

	WebDriver driver;

	// Receives the driver from the test class
	// PageFactory.initElements(driver, this) -
	// scans the class and links all @FindBy annotations to real browser elements
	public ProductCatalog(WebDriver driver) {

		// initialization
		super(driver);
		this.driver = driver;
		// PageFactory->initializes elements marked with @FindBy
		PageFactory.initElements(driver, this);
	}
	// List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));

	// FindBy → Page Factory annotation to locate element
	@FindBy(css = ".mb-3")
	List<WebElement> products;
	
	@FindBy(css="#ng-animating")
	WebElement spinner;
	
	
		
	By productsBy = By.cssSelector(".mb-3");
	By addToCart = By.cssSelector(".card-body button:last-of-type ");
	By toastMessage=By.cssSelector("#toast-container");

	public List<WebElement> getProductList() {
		waitForElementToAppear(productsBy);
		return products;
	}

	public WebElement getProductByName(String productName) {
		WebElement prod = getProductList().stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst()
				.orElse(null);

		return prod;
	}
	
	public void addProductToCart(String productName) throws InterruptedException {

		WebElement prod=getProductByName(productName);
		prod.findElement(addToCart).click();
		waitForElementToAppear(toastMessage);
		waitForElementToDisappear(spinner);
	}

}