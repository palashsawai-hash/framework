package palash.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;

public class ScreenshotListener implements ITestListener{
	@AfterMethod
	public void onTestFailure(ITestResult result) {
		
		System.out.println("Test Failed: "+result.getName());
		if(result.getStatus()==ITestResult.FAILURE)
		{
			palash.utilities.ScreenshotUtility.capture(result);
		}
		
		
	}
	

}
