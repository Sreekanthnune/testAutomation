package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	private static Properties properties;
	static {
		try {
			FileInputStream fileInputStream = new FileInputStream(
					(System.getProperty("user.dir") + "/src/test/resources/config.properties"));
			properties = new Properties();
			properties.load(fileInputStream);
		} catch (IOException e) {
			e.printStackTrace();
			System.out.println("Failed to load config.properties file: " + e.getMessage());
			e.printStackTrace();
		}
	}

	public static String getProperty(String key) {
		return properties.getProperty(key);
	}

	public static String getBrowser() {
		return properties.getProperty("browser");
	}

	public static boolean isHeadless() {
		return Boolean.parseBoolean(properties.getProperty("headless"));
	}

	public static String getBaseUrl() {
		return properties.getProperty("baseUrl");
	}

	public static long getImplicitWait() {
		return Long.parseLong(properties.getProperty("implicitWait"));
	}

	public static long getExplicitWait() {
		return Long.parseLong(properties.getProperty("explicitWait"));
	}

}
