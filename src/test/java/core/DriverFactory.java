package core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

	private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

	public static void initDriver(String browser, boolean headless) {
		if (DRIVER.get() == null) {
			switch (browser.toLowerCase()) {
			case "firefox":
//				WebDriverManager.firefoxdriver().setup();
				FirefoxOptions firefoxOptions = new FirefoxOptions();
				if (headless) {
					firefoxOptions.addArguments("--headless");
				}
				DRIVER.set(new FirefoxDriver(firefoxOptions));
				System.out.println("✅ Firefox driver initialized");
				break;

			case "edge":

//				String edgeDriverPath = "C:/Users/srikh/msedgedriver.exe";
				try {
//					System.setProperty("webdriver.edge.driver", edgeDriverPath);
					EdgeOptions edgeOptions = new EdgeOptions();
					if (headless) {
						edgeOptions.addArguments("--headless");
					}
					DRIVER.set(new EdgeDriver(edgeOptions));
					System.out.println("✅ Edge driver initialized from local path");
				} catch (Exception e) {

					System.out.println("⚠️ Local Edge driver not found, using WebDriverManager...");
//					WebDriverManager.edgedriver().setup();
					EdgeOptions edgeOptions = new EdgeOptions();
					if (headless) {
						edgeOptions.addArguments("--headless");
					}
					DRIVER.set(new EdgeDriver(edgeOptions));
					System.out.println("✅ Edge driver initialized via WebDriverManager");
				}
				break;

			default: 
//				WebDriverManager.chromedriver().setup();
				ChromeOptions chromeOptions = new ChromeOptions();
				if (headless) {
					chromeOptions.addArguments("--headless");
				}
				DRIVER.set(new ChromeDriver(chromeOptions));
				System.out.println("✅ Chrome driver initialized");
			}
		}
	}

	
	public static WebDriver getDriver() {
		if (DRIVER.get() == null) {
			System.out.println("⚠️ Warning: Driver not initialized. Call initDriver() first.");
		}
		return DRIVER.get();
	}

	
	public static void quitDriver() {
		if (DRIVER.get() != null) {
			DRIVER.get().quit();
			DRIVER.remove();
			System.out.println("✅ Driver quit successfully");
		}
	}
}