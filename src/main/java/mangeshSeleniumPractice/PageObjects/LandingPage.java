package mangeshSeleniumPractice.PageObjects;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import mangeshSeleniumPractice.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent{
	
	WebDriver driver;
	String globalDataFilePath = System.getProperty("user.dir")
			+"\\src\\main\\java\\mangeshSeleniumPractice\\Resources\\GolbalData.properties";
	
	public LandingPage(WebDriver driver)
	{
		this.driver  = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="#user-name")
	WebElement userName;
	
	@FindBy(css="#password")
	WebElement password;
	
	@FindBy(css="#login-button")
	WebElement loginBTN;
	
	public ProductCatalogPage loginToApplication() throws IOException, InterruptedException
	{
		userName.sendKeys(loadPropertiesFile(globalDataFilePath).getProperty("standardUser"));
		password.sendKeys(loadPropertiesFile(globalDataFilePath).getProperty("secret_key"));
		loginBTN.click();
		ProductCatalogPage productCatalog = new ProductCatalogPage(driver);
		return productCatalog;
	}
	

}
