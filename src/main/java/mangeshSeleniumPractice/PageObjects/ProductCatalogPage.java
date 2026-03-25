package mangeshSeleniumPractice.PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import mangeshSeleniumPractice.AbstractComponents.AbstractComponent;

public class ProductCatalogPage extends AbstractComponent{
	WebDriver driver;
	
	public ProductCatalogPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css="div.inventory_item_description")
	List<WebElement> allItemsList;
	
	By addToCartBTN = By.cssSelector(" div button");
	
	@FindBy(css="div#shopping_cart_container a")
	WebElement cartBTN;
	
	
	public void selectProductByName(String productName) throws InterruptedException
	{
		WebElement ele = allItemsList.stream().filter(item->
		item.findElement(By.cssSelector(" div a")).getText().equalsIgnoreCase(productName)).findFirst().orElse(null);
		Thread.sleep(5000);
		ele.findElement(addToCartBTN).click();
	}
	
	public CartPage goToCartPage()
	{
		cartBTN.click();
		CartPage cartPage = new CartPage(driver);
		return cartPage;
	}
	
	
	
}
