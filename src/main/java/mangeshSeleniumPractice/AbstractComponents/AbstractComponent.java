package mangeshSeleniumPractice.AbstractComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class AbstractComponent {
	
	public Properties loadPropertiesFile(String filePath) throws IOException
	{
		Properties prop = new Properties();
		File file = new File(filePath);
		FileInputStream fis = new FileInputStream(file);
		prop.load(fis);
		return prop;
	}

}
