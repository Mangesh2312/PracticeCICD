package mangeshSeleniumPractice.Tests;

import java.io.IOException;

import org.testng.annotations.Test;

import mangeshSeleniumPractice.PageObjects.CartPage;
import mangeshSeleniumPractice.PageObjects.ProductCatalogPage;
import mangeshSeleniumPractice.TestComponents.BaseTest;

public class SubmitOrderTest extends BaseTest {
	
	@Test
	public void submitOrder() throws IOException, InterruptedException
	{
		landingPage = goToLandingPage();
		ProductCatalogPage productCatalog =landingPage.loginToApplication();
		productCatalog.selectProductByName("Sauce Labs Bike Light");
		CartPage cartPage = productCatalog.goToCartPage();
		Thread.sleep(5000);
	}

}
