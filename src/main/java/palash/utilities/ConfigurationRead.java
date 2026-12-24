package palash.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class ConfigurationRead {
	private static final Properties property = new Properties();

	static {
		try {
			File file = new File(
					"C:\\Users\\PALASH\\Desktop\\eclipse-workspace\\SELENIUM-GIT\\src\\test\\resources\\Config.properties");
			FileInputStream stream = new FileInputStream(file);
			property.load(stream);
		} catch (IOException e) {
			System.out.println("Could not find the config : " + e);
		}
	}
	
	public static String receiveProperty(String keyVal) {
		String cmd = property.getProperty(keyVal);
		return (cmd != null) ? cmd : property.getProperty(keyVal);
	}

}
