package palash.utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

	private static final ThreadLocal<WebDriver> DRIVER=new ThreadLocal<>();

	public static void init(String browser)
	{
		WebDriver driver;
		
		switch(browser.toLowerCase())
		{
		case "Firefox" : driver= new FirefoxDriver();
						 break;
		
		case "Edge"	   : driver = new EdgeDriver();
		
		
		default			: ChromeOptions options=new ChromeOptions();
							options.addArguments("--start-maximized", "--incognito");
							driver=new ChromeDriver(options);
							DRIVER.set(driver);
		}
		
	}
	
	public static WebDriver getDriver(WebDriver driver)
	{
		return DRIVER.get();
		
	}
	
	public static void tearDown(WebDriver driver)
	{
		if(DRIVER.get()!=null)
		{
			DRIVER.get().quit();
			DRIVER.remove();
			
		}
	}
	
	
	
	
	
	
	
}
