package mangeshSeleniumPractice.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;

import mangeshSeleniumPractice.AbstractComponents.AbstractComponent;
import mangeshSeleniumPractice.PageObjects.LandingPage;


public class BaseTest extends AbstractComponent{

	public WebDriver driver;
	String globalDataFilePath = System.getProperty("user.dir")+"\\src\\main\\java\\mangeshSeleniumPractice\\Resources\\GolbalData.properties";
	Properties prop;
	public LandingPage landingPage;
	
	public WebDriver initializeDriver() throws IOException
	{
		prop = loadPropertiesFile(globalDataFilePath);
		String browserName =  prop.getProperty("browser");
		if(browserName.equalsIgnoreCase("chrome"))
		{
			ChromeOptions options = new ChromeOptions();
			
			Map<String, Object> prefs = new HashMap<>();
	        prefs.put("credentials_enable_service", false);
	        prefs.put("profile.password_manager_enabled", false);
	        prefs.put("profile.password_manager_leak_detection", false);

	        options.setExperimentalOption("prefs", prefs);

	        // Disable "password leak detection" popup
	        options.addArguments("--disable-save-password-bubble");
	        options.addArguments("--disable-password-manager-reauthentication");
	       
			driver = new ChromeDriver(options);
			driver.manage().window().maximize();
		}
		return driver;
	}
	
	
	public LandingPage goToLandingPage() throws IOException
	{
		landingPage =new LandingPage(initializeDriver());
		prop = loadPropertiesFile(globalDataFilePath);
		driver.get(prop.getProperty("url"));
		
		return landingPage;
	}
	
	@AfterTest
	public void tearDown()
	{
		driver.quit();
	}
	
}
