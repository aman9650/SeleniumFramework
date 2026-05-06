package acadmy.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import acadmy.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent{
	
	WebDriver driver;
	
	//Receives the driver from the test class
	//PageFactory.initElements(driver, this) -
	//scans the class and links all @FindBy annotations to real browser elements
	public LandingPage (WebDriver driver){
		
		super(driver);// we are sending driver to Parent class with use of super()
		// initialization 
		this.driver=driver;
		//PageFactory->initializes elements marked with @FindBy 
		PageFactory.initElements(driver,this);
	}
	
	//FindBy → Page Factory annotation to locate element
	@FindBy(id="userEmail")  // means-> driver.findElement(By.id("userEmail")) 
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement passwordEle;
	
	@FindBy(id="login")
	WebElement submit;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessage;
	
	// writing action methods
	public ProductCatalog loginApplication(String email,String password) 
	{
		userEmail.sendKeys(email);
		passwordEle.sendKeys(password);
		submit.click();
		
		//here we know that we will land on productCaatlogPage for sure so we can return it here
		ProductCatalog productCatalogue=new ProductCatalog(driver);
		return productCatalogue;
	}
	public String getErrorMessage() {
		waitForWebElementToAppear(errorMessage);
		return errorMessage.getText();
	}
	
	public  void goTo() {
		driver.get("https://www.rahulshettyacademy.com/client");
	}
	

}
