package palash.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import palash.baseTest.BaseTest;
import palash.utilities.DriverFactory;
//@Listeners(palash.listeners.ScreenshotListener.class)
public class LoginData extends BaseTest{
	
	@Test(dataProvider="Data",dataProviderClass=palash.utilities.ExcelUtility.class,description="Login Test")
	public void Login(String name, String LastName)
	{
		System.out.println("My Name is "+name+" and my Last Name is "+LastName);
		
		
	}
	
	@Test(description="Dummy Test")
	public void DummyTest()
	{
		Assert.assertEquals(DriverFactory.getDriver().getTitle(), "Google1234");
		
	}

}
