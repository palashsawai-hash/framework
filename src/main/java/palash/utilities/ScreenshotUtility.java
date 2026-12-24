package palash.utilities;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class ScreenshotUtility implements ITestListener {
	
	
	 
	
	
	public static void capture(ITestResult result) {
		
			String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
			String fileName = result.getName() + "_" + time + ".png";
			try {
			File src = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.FILE);
			Path dest = Paths.get(System.getProperty("user.dir")+"\\target", "screenshots", fileName);
			Files.createDirectories(dest.getParent());
			Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);
			} catch (IOException e) {
			throw new RuntimeException("Could not save screenshot", e);
			}
		}
		
		//return "screenshots/" + fileName;
		}

