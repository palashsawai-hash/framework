package palash.utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

	private static final ThreadLocal<WebDriver> DRIVER=new ThreadLocal<>();
	//Always keep it private 
	protected static WebDriver driver;
	public static void init()
	{
		driver = null;
		String browser=ConfigurationRead.receiveProperty("browser");
		switch(browser)
		{
		case "Firefox" : driver= new FirefoxDriver();
						 break;
		
		case "Edge"	   : driver = new EdgeDriver();
						 break;
		
		case "Chrome"	: ChromeOptions options=new ChromeOptions();
							options.addArguments("--start-maximized", "--incognito");
							driver=new ChromeDriver(options);
							
							break;
		
		default : System.out.println("Please provide a valid browser name");
							
		}
		
		DRIVER.set(driver);
		
		
	}
	
	public static WebDriver getDriver()
	{	if(DRIVER.get()==null)init();
		return DRIVER.get();
	}
	
	public static void tearDown()
	{
		if(DRIVER.get()!=null)
		{
			DRIVER.get().quit();
			DRIVER.remove();
			
		}
	}
	
	
	
	
	
	
	
}
