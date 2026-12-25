package palash.baseTest;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import palash.utilities.ConfigurationRead;
import palash.utilities.DriverFactory;
import palash.utilities.DriverFactory.*;

public class BaseTest extends DriverFactory{
	@BeforeMethod
	public static void setup()
	{
		driver.get(ConfigurationRead.receiveProperty("url"));
	}
	//Comment down for the git 
	
	//@AfterMethod(alwaysRun=true)
	public static void tearDown()
	{
		DriverFactory.tearDown();
	}
	
}
