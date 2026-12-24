package palash.page.objects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import palash.base.BaseTest;



public class BasePage extends BaseTest{
	
	protected WebDriver driver;
	protected WebDriverWait wait;
	protected Actions act;
	protected Select select;
	
	
	public BasePage(WebDriver driver)
	{
		this.driver=driver;
		this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		this.act=new Actions(driver);
		
	}

	protected void click(By Locator)
	{
		driver.findElement(Locator).click();
		
	}
	
	protected void enterKey(By Locator, String value)
	{
		driver.findElement(Locator).sendKeys(value);
	}
	
	protected void clickLink(By Locator,String value)
	{
		driver.findElement(Locator);
	}
	
	protected void selectDropdownVal(By Locator)
	{
		
	}
	
}
