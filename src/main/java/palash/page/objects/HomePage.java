package palash.page.objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage{
	
	private final By loginText=By.id("");
	private final By passswordText=By.id("");
	
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	

}
